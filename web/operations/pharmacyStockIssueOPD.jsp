<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.PharmacyStockIssueItemTbl"%>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.DrugsVo"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance(); %>
<%	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdfTime=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
  	SimpleDateFormat sdfDB=	new SimpleDateFormat("yyyy-MM-dd");	
  	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);
%>

<jsp:useBean id="form" class="com.cgsl.neura.bean.PharmacyStockIssueItemTbl" scope="page" />
<jsp:useBean id="formOPD" class="com.cgsl.neura.bean.DrugsVo" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
                .tblFooters {
					FONT-WEIGHT: normal; BACKGROUND: #d3dce3; COLOR: #000000
				}
                .highRiskColor {
					color: #FFFFFF;
					background-color: Red;
					font-weight: bold;
				}
				.laslColor {
					color: #FFFFFF;
					background-color: Blue;
					font-weight: bold;
				}
				.antiBioColor {
					color: #FFFFFF;
					background-color: Orange;
					font-weight: bold;
				}
		</style>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>	
<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/wrapr.js"></script>
<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/helper.js"></script>
<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/system.js"></script>	
<script language="javaScript" type="text/javascript" src="js/jquery.simplemodal.js"></script>		
		<script>
			function set(target) {
				
				document.saveForm.dispatch.value				=	target;
				$('#saveForm').trigger('submit');
			}
			
			
			//Invoice link start here
			async function paymentlinkLab(target) {
				console.log("episode==="+document.getElementById("episodeId").value+"==="+"patId==="+document.getElementById("patientId").value+"==="+"patName==="+document.getElementById("patientName").value+"==="+"gender==="+document.getElementById("gender").value+"==="+"FullYear==="+document.getElementById("FullYear").value+"==="+"abhaAddress==="+document.getElementById("abhaAddress").value+"==="+"abhaNumber==="+document.getElementById("abhaNumber").value);
					
					if (document.getElementById('BooleanFlag')?.value !== "true" &&
							((document.getElementById("abhaAddress")?.value !== '' && document.getElementById("abhaAddress")?.value !== null) ||
								(document.getElementById("abhaNumber")?.value !== '' && document.getElementById("abhaNumber")?.value !== null))) { 
							if(document.getElementById("adbmM2Invoice").checked == true ){
								const records = [
								{
									id: "IV"+document.getElementById("episodeId").value,
									title: "Invoice Record",
								}
								]
								const patient = {
									id: document.getElementById("patientId").value,
									name: document.getElementById("patientName").value,
									gender: document.getElementById("gender").value,
									birthYear: document.getElementById("FullYear").value,
									abhaAddress: document.getElementById("abhaAddress").value,
									abhaNumber: document.getElementById("abhaNumber").value
								}
								
								const link = await wrapr.linkRecord('Records for '+formatDate(new Date()), patient, records, 'HealthDocumentRecord');
								console.log(link);
								if (link.status === false) {
									alert("Unable to link Record");
									document.getElementById('save').disabled=false;
									return false;
								}

							} else {
								const deeplink = await wrapr.deeplinkRecord(document.getElementById("phoneNo").value);
								if (deeplink.status === false) {
									alert("Unable to deep link Record");
									document.getElementById('save').disabled=false;
									return false;
								}
							}
					    }
					//}
					set(target);
					$("#saveForm").submit() 
				}
			//Invoice link end here
			
			
			
			
			//<![CDATA[ 
		function dynamicCal(iteration) {
			$('#chequeDate'+iteration).datepicker({ 
				minDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true
			});
		}
		$(function(){
			$(function() {
			   $('#date').datepicker({dateFormat: 'dd/mm/yy',minDate:0});
			});
			 $('#chequeDate2').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
			});
		});//]]>
		//<![CDATA[ 
		$(function(){
			$(function() {
			   $('#cdate').datepicker({dateFormat: 'dd/mm/yy',minDate:0});
			});
		});//]]>
		function calcBalance() {
			var recAmt 		= 	document.getElementById('recAmt').value;
			var netamt 		= 	document.getElementById('netAmt').value;
			
			var authamount =netamt-recAmt;
			document.getElementById("outamt").value = authamount.toFixed(2);
				if(recAmt != null && recAmt != "" && netamt != null && netamt != "") {
					var bal 	= 	parseFloat(netamt)-parseFloat(recAmt);
					document.getElementById('bal').value				=	bal.toFixed(2);
				}
			if(parseFloat(recAmt)<=parseFloat(netamt) ){
				flag1= true;
			}else{
				jQuery.blockUI({ 
						theme:     true, 
						title:    'OP Pharmacy billing issue', 
						message:  'Please enter less than or equal to Net Amount', 
						timeout:   2000 
				});
				document.getElementById("recAmt").value ='';
				document.getElementById('bal').value ='';
				document.getElementById('outamt').value ='';
				flag1= false;
			}
				if(recAmt==0.0 && flag1){
					document.getElementById("multiPaymentTbl").style.display="none";
					document.getElementById("btnAdd").style.display="none";
				}else{			
					document.getElementById("multiPaymentTbl").style.display="table";
					document.getElementById("btnAdd").style.display="table";
				}
				
				var totAmount 		= 	document.getElementById('totAmount').value;   
				var discAmt 		= 	document.getElementById('discAmt').value;   
				if(parseFloat(recAmt)==parseFloat(totAmount)){
					if(parseFloat(discAmt)<=0.0){
						document.getElementById("authenticateABC").style.display="none";
					}
				}else{			
					document.getElementById("authenticateABC").style.display="table-row";
				}
				//document.getElementById("amt2").value = parseFloat(document.getElementById("recAmt").value);
				if(document.getElementById("recAmt").value!=""){
					//alert("if");
					document.getElementById("amt2").value = parseFloat(document.getElementById("recAmt").value);
				}else{
					document.getElementById("amt2").value = parseFloat(document.getElementById("netAmt").value);
				}
			
			
			}
			
			function changeMandotory(value){
				
			if(value==1002 || value==1006){	
			
				$('#remarks2').toggleClass("validate[optional]");
			}else{
				$('#remarks2').addClass("validate[optional]");
			}
			/* if(value==1001 || value==1002 || value==1003  || value==1004 || value==1005){
				$('#tid2').removeClass("validate[required, custom[onlyNumbers,minSize[10],maxSize[10]]]");
				
			}else{
				$('#tid2').addClass("validate[required, custom[onlyNumbers,minSize[10],maxSize[10]]]");
			} */
			if(value==1004 || value==1005){
				//alert(value);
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
				//alert("rk");
				//alert(value);
				//$('#amt').show();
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
				//$('#amt').show();
				$('#amt2').addClass("validate[required,custom[amount]]");
				//$('#holderName2').addClass("validate[optional,custom[onlyLetterSp]]");
				//$('#cardNumber2').addClass("validate[optional, custom[onlyNumbers,maxSize[16]]]");
				//$('#bank2').addClass("validate[optional]");
				//$('#cardType2').addClass("validate[optional]");
				//$('#batchNo2').addClass("validate[optional]");
				//$('#approvalNo2').addClass("validate[optional]");
				//$('#chequeDate2').addClass("validate[required, text-input datepicker]");
				//$('#chequeNeftRno2').addClass("validate[optional]");
				//$('#remove').addClass("validate[optional]");
				//$('#tid2').removeClass("validate[optional, custom[onlyNumbers,minSize[10],maxSize[10]]]");
			}
			
		}
			function showPaymentModeValues(val) {
				if(val == '1001') {
					document.getElementById('credit1').style.display	=	"none";
					document.getElementById('credit2').style.display	=	"none";
					document.getElementById('credit3').style.display	=	"none";
					document.getElementById('credit4').style.display	=	"none";
					document.getElementById('cheque1').style.display	=	"none";
					document.getElementById('cheque2').style.display	=	"none";
					document.getElementById('cheque3').style.display	=	"none";
					
				} else if(val == '1002' || val == '1003') {
					document.getElementById('credit1').style.display	=	"table-row";
					document.getElementById('credit2').style.display	=	"table-row";
					document.getElementById('credit3').style.display	=	"table-row";
					document.getElementById('credit4').style.display	=	"table-row";
					document.getElementById('cheque1').style.display	=	"none";
					document.getElementById('cheque2').style.display	=	"none";
					document.getElementById('cheque3').style.display	=	"none";
					
				} else {
					document.getElementById('credit1').style.display	=	"none";
					document.getElementById('credit2').style.display	=	"none";
					document.getElementById('credit3').style.display	=	"none";
					document.getElementById('credit4').style.display	=	"none";
					document.getElementById('cheque1').style.display	=	"table-row";
					document.getElementById('cheque2').style.display	=	"table-row";
					document.getElementById('cheque3').style.display	=	"table-row";
					
				}
				resetPaymentModeValues();
			}
			
			
			
			function validations(target) {
				
				paymentlinkLab(target);
			}
			
			function resetValidation(){
				$('#saveForm')[0].submit();
			}
			
			function loadValues() {
				
			<%
 				//HttpSession session		=	request.getSession(false);
				//UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				//String loc				=	user.getMasterLocationTbl().getLocationCode();
				//String store 			= 	user.getMasterStoreTbl().getStoreCode();
			%>
			
			<%	if(request.getAttribute("formBean") != null) {
					form 				=	(PharmacyStockIssueItemTbl) request.getAttribute("formBean"); 
					if(form.getPharStockIssueHeaderTbl().getCustomerType() == "opd") {		%>
					
						document.getElementById("patientId").value		=	'<%=form.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId()%>';
						
						document.getElementById("patientName").value	=	'<%=form.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getFirstName()%>';
						document.getElementById("episodeId").value		=	'<%=form.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId()%>';
						
			<%			if(form.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob() != null) { %>
							document.getElementById("age").value		=	'<%=util.convertDatetoAge(
							
							sdfDB.format(form.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob()))%>';
			<%			}	%>
			
			alert('<%=form.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getInvoiceLinked()%>');
						document.getElementById("prescribedBy").value	=	'<%=form.getPharStockIssueHeaderTbl().getPatientClinicalRecordTbl().getEmpDetailsTbl().getFirstName()%>';
						
			<%			ArrayList plList 	= 	new ArrayList();
						plList 				= 	(ArrayList)request.getAttribute("prescribedList"); 						
						if(plList.size() == 0) { 	%>
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Pharmacy Stock Issue', 
								message:  'No Drugs are Ordered/Pending for this Patient',
								timeout:   2000 
							});
			<%			}
					} 	
				}	%>
				
			}
			
			function updatePharmacyRowsFromPopup(val1,val2,val3,val4,val5,val6,val7,val8,val9,iteration){
				//alert("venky1");
				document.getElementById('locationId'+iteration).value=val8;
				document.getElementById('storeId'+iteration).value=val9;
				$('#reasonForChange'+iteration).addClass("validate[required]");
				document.getElementById('changedDrugId'+iteration).value=document.getElementById('drugsId'+iteration).value;
				document.getElementById('pharmacyCheck'+iteration).checked=false;
				document.getElementById('drugsId'+iteration).value=val1;
				document.getElementById('drugName'+iteration).value=val2;
				document.getElementById('batchNoText'+iteration).innerHTML=val3;
				document.getElementById('batchNo'+iteration).value=val3;
				document.getElementById('expDateText'+iteration).innerHTML=val4;
				document.getElementById('expDate'+iteration).value=val4;
				document.getElementById('mrpText'+iteration).innerHTML=val6;
				document.getElementById('mrp'+iteration).value=val6;
				//document.getElementById('vatText'+iteration).innerHTML=val7;
				//document.getElementById('vat'+iteration).value=val7;
				document.getElementById('drugStockText'+iteration).innerHTML=val5;
				document.getElementById('drugStock'+iteration).value=val5;
				var orderQtyTxt	=	document.getElementById('drugQtyText'+iteration).value;;
				document.getElementById('drugCfrmQty'+iteration).value=orderQtyTxt;
				//document.getElementById('drugCfrmQty'+iteration).value=val5;
				document.getElementById('balQty'+iteration).value=document.getElementById('drugQty'+iteration).value-orderQtyTxt;
				document.getElementById('drugAmount'+iteration).value="0";
				document.getElementById('modifyDrug'+iteration).disabled=true;
				//document.getElementById('resetDrug'+iteration).disabled=true;
				calculateOPDLineAmount(iteration);
				deleteRowsForMaterialAddingFromPopup(document.getElementById('changedDrugId'+iteration).value,iteration);
			}
			
			function addPharmacyRowsFromPopup(val1,val2,val3,val4,val5,val6,val7,val8,val9,iteration){
				//alert("venky12");
				addPharmacyRowsFromOPD('');
				
				var len	=	document.saveForm.pharmacyTblLength.value
				document.getElementById('locationId'+len).value=val8;
				document.getElementById('storeId'+len).value=val9;
				$('#reasonForChange'+len).addClass("validate[required]");
				document.getElementById('drugsId'+len).value=val1;
				document.getElementById('changedDrugId'+len).value=document.getElementById('changedDrugId'+iteration).value;
				document.getElementById('drugName'+len).value=val2;
				
				document.getElementById('genericNameText'+len).innerHTML=document.getElementById('genericNameText'+iteration).innerHTML;
				document.getElementById('genericName'+len).value=document.getElementById('genericName'+iteration).value;
				
				document.getElementById('batchNoText'+len).innerHTML=val3;
				document.getElementById('batchNo'+len).value=val3;
				document.getElementById('expDateText'+len).innerHTML=val4;
				document.getElementById('expDate'+len).value=val4;
				document.getElementById('mrpText'+len).innerHTML=val6;
				document.getElementById('mrp'+len).value=val6;
				document.getElementById('vatText'+len).innerHTML=val7;
				document.getElementById('vat'+len).value=val7;
				document.getElementById('drugStockText'+len).innerHTML=val5;
				document.getElementById('drugStock'+len).value=val5;
				
				document.getElementById('drugQtyText'+len).value=document.getElementById('drugQtyText'+iteration).value;
				document.getElementById('drugQty'+len).value=document.getElementById('drugQty'+iteration).value;
				
				document.getElementById('issueQtyText'+len).innerHTML=document.getElementById('issueQtyText'+iteration).innerHTML;
				document.getElementById('issueQty'+len).value=document.getElementById('issueQty'+iteration).value;
				
				document.getElementById('drugCfrmQty'+len).value="0";
				document.getElementById('balQty'+len).value=document.getElementById('balQty'+iteration).value;
				document.getElementById('drugAmount'+len).value="0";
				document.getElementById('dosageDetails'+len).value=document.getElementById('dosageDetails'+iteration).value;
				//document.getElementById('generatedDate'+len).value=document.getElementById('generatedDate'+iteration).value;
				document.getElementById('modifyDrug'+len).disabled=true;
				//document.getElementById('resetDrug'+len).disabled=true;
			}
			
			/*function deleteRowsForMaterialAddingFromPopup(matID,iteration){
				var tbllen 	= 	document.saveForm.pharmacyTblLength.value;
				for(var i=1;i<=tbllen;i++){
					if(document.getElementById("drugsId"+i).value==matID && i!=iteration){
						deleteRowFromPharmacyTbl(i);
						tbllen	=	tbllen-1;
					}
				}	
			}*/
			
			function deleteRowsForMaterialAddingFromPopup(matID,iteration){
				var tbllen 	= 	document.saveForm.pharmacyTblLength.value;
				var temp	=	0;
				for(var i=1;i<=tbllen;i++){
					//alert('tbl lem-----'+tbllen+'----iteration-----'+iteration+'--------i-----'+i+'-----matid---'+document.getElementById("drugsId"+i).value+'----del----'+matID);
					if(document.getElementById("drugsId"+i).value==matID && i!=iteration){
						deleteRowFromPharmacyTbl(i);
						if(i<iteration){
							iteration = iteration - 1;
						}
						//console.log('del-------'+i);
						i=i-1;
						tbllen	=	tbllen-1;
					}
				}	
			}
			
			function deleteRowFromPharmacyTbl(index){
				var length=document.saveForm.pharmacyTblLength.value;
				document.getElementById("pharmacyTbl").deleteRow(index);
				for(var i=index+1;i<=length;i++) {
					(function(i) {
						var j	=	i-1;
						document.getElementById('gSno' + i).id					=	'gSno' + j;
						document.getElementById('gSno' + j).name				=	'gSno' + j;
						document.getElementById('gSno' + j).innerHTML 			=	j;
						document.getElementById('pharmacyCheck'+i).id			=	'pharmacyCheck' + j;
						document.getElementById('pharmacyCheck'+j).name			=	'pharmacyCheck' + j;
						document.getElementById('pharmacyCheck'+j).onchange 	= 	function() { getTotOPDAmount(j)};
						document.getElementById('documentId'+i).id				=	'documentId' + j;
						document.getElementById('documentId'+j).name			=	'documentId' + j;
						document.getElementById('locationId' + i).id			=	'locationId' + j;
						document.getElementById('locationId' + j).name			=	'locationId' + j;
						document.getElementById('storeId' + i).id				=	'storeId' + j;
						document.getElementById('storeId' + j).name				=	'storeId' + j;
						document.getElementById('movementType' + i).id			=	'movementType' + j;
						document.getElementById('movementType' + j).name		=	'movementType' + j;
						document.getElementById('drugsId' + i).id				=	'drugsId' + j;
						document.getElementById('drugsId' + j).name				=	'drugsId' + j;
						document.getElementById('changedDrugId' + i).id			=	'changedDrugId' + j;
						document.getElementById('changedDrugId' + j).name		=	'changedDrugId' + j;
						document.getElementById('changedQnty' + i).id			=	'changedQnty' + j;
						document.getElementById('changedQnty' + j).name			=	'changedQnty' + j;
						document.getElementById('drugName' + i).id				=	'drugName' + j;
						document.getElementById('drugName' + j).name			=	'drugName' + j;
						document.getElementById('genericNameText' + i).id		=	'genericNameText' + j;
						document.getElementById('genericNameText' + j).name		=	'genericNameText' + j;
						document.getElementById('genericName' + i).id			=	'genericName' + j;
						document.getElementById('genericName' + j).name			=	'genericName' + j;
						document.getElementById('scheduled' + i).id				=	'scheduled' + j;
						document.getElementById('scheduled' + j).name			=	'scheduled' + j;
						document.getElementById('batchNoText' + i).id			=	'batchNoText' + j;
						document.getElementById('batchNoText' + j).name			=	'batchNoText' + j;
						document.getElementById('batchNo' + i).id				=	'batchNo' + j;
						document.getElementById('batchNo' + j).name				=	'batchNo' + j;
						document.getElementById('expDateText' + i).id			=	'expDateText' + j;
						document.getElementById('expDateText' + j).name			=	'expDateText' + j;
						document.getElementById('expDate' + i).id				=	'expDate' + j;
						document.getElementById('expDate' + j).name				=	'expDate' + j;
						document.getElementById('mrpText' + i).id				=	'mrpText' + j;
						document.getElementById('mrpText' + j).name				=	'mrpText' + j;
						document.getElementById('mrp' + i).id					=	'mrp' + j;
						document.getElementById('mrp' + j).name					=	'mrp' + j;
						document.getElementById('vatText' + i).id				=	'vatText' + j;
						document.getElementById('vatText' + j).name				=	'vatText' + j;
						document.getElementById('vat' + i).id					=	'vat' + j;
						document.getElementById('vat' + j).name					=	'vat' + j;
						document.getElementById('vatAmt' + i).id				=	'vatAmt' + j;
						document.getElementById('vatAmt' + j).name				=	'vatAmt' + j;
						document.getElementById('drugStockText' + i).id			=	'drugStockText' + j;
						document.getElementById('drugStockText' + j).name		=	'drugStockText' + j;
						document.getElementById('drugStock' + i).id				=	'drugStock' + j;
						document.getElementById('drugStock' + j).name			=	'drugStock' + j;
						document.getElementById('drugQtyText' + i).id			=	'drugQtyText' + j;
						document.getElementById('drugQtyText' + j).name			=	'drugQtyText' + j;
						document.getElementById('drugQty' + i).id				=	'drugQty' + j;
						document.getElementById('drugQty' + j).name				=	'drugQty' + j;
						document.getElementById('issueQtyText' + i).id			=	'issueQtyText' + j;
						document.getElementById('issueQtyText' + j).name		=	'issueQtyText' + j;
						document.getElementById('issueQty' + i).id				=	'issueQty' + j;
						document.getElementById('issueQty' + j).name			=	'issueQty' + j;
						document.getElementById('drugCfrmQty' + i).id			=	'drugCfrmQty' + j;
						document.getElementById('drugCfrmQty' + j).name			=	'drugCfrmQty' + j;
						document.getElementById('drugCfrmQty'+j).onchange 		= 	function(){calculateOPDLineAmount(j)};
						document.getElementById('balQty' + i).id				=	'balQty' + j;
						document.getElementById('balQty' + j).name				=	'balQty' + j;
						document.getElementById('drugAmount' + i).id			=	'drugAmount' + j;
						document.getElementById('drugAmount' + j).name			=	'drugAmount' + j;
						document.getElementById('discountPer' + i).id			=	'discountPer' + j;
						document.getElementById('discountPer' + j).name			=	'discountPer' + j;
						document.getElementById('discountPer'+j).onchange 		= 	function(){calculateDiscAmount(j)};
						document.getElementById('discAmnt' + i).id				=	'discAmnt' + j;
						document.getElementById('discAmnt' + j).name			=	'discAmnt' + j;
						document.getElementById('discAmnt'+j).onchange 		= 	function(){calculateDiscAmount2(j)};
						document.getElementById('reasonForChange' + i).id		=	'reasonForChange' + j;
						document.getElementById('reasonForChange' + j).name		=	'reasonForChange' + j;
						document.getElementById('drugInstruction' + i).id		=	'drugInstruction' + j;
						document.getElementById('drugInstruction' + j).name		=	'drugInstruction' + j;
						document.getElementById('dosageDetails' + i).id			=	'dosageDetails' + j;
						document.getElementById('dosageDetails' + j).name		=	'dosageDetails' + j;
						document.getElementById('modifyDrug' + i).id			=	'modifyDrug' + j;
						document.getElementById('modifyDrug' + j).name			=	'modifyDrug' + j;
						document.getElementById('modifyDrug'+j).onclick 		= 	function(){ PopupCenter('changeDrugsMaterial.jsp?iteration='+j,'111',835,650,'search')};
					}(i));	
				}
				document.getElementById('pharmacyTblLength').value		=	length-1;
			}
			
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL		=	""+pageURL+"&criteria="+criteria;
				var left 		= 	(screen.width/2)-(w/2)+85;
				var top 		= 	(screen.height/2)-(h/2)-32;
				var targetWin 	= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			
			function opdDrugs(){
				document.getElementById('cashType').click();
			<%	if(request.getAttribute("formBeanDetails")!=null){%>
					document.getElementById("patientId").value = '<%= request.getParameter("patientId")%>';
				// added for fetching the patient data from the backed...
			    <%
				 System.out.println("testing the values...........");
				String abhaNumber="";
				String abhaAddress="";
				String phoneNo ="";
				String gender="";
				 String DOB = util.patientDob(request.getParameter("patientId"));
				 String patientDateOfBirth = "";
				PatientDetailsTbl patdetails= (PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId" , request.getParameter("patientId"), 0, 0l);
				if(patdetails!=null) {
					
				abhaNumber = patdetails.getAbhaNumber();
				abhaAddress =patdetails.getAbhaAddress();
				phoneNo = patdetails.getMobile();
				gender= patdetails.getMasterGenderTbl().getGenderDesc();
				
			}
			%>
			
			document.getElementById("abhaNumber").value='<%=abhaNumber%>';
					document.getElementById("abhaAddress").value='<%=abhaAddress%>';
					document.getElementById("phoneNo").value='<%=phoneNo%>';
					document.getElementById("gender").value='<%=gender%>';
					document.getElementById("FullYear").value='<%=DOB%>';
					
					
					//alert(document.getElementById("abhaNumber").value+"***"+ document.getElementById("abhaAddress").value +"***"+ document.getElementById("phoneNo").value+"***"+document.getElementById("gender").value+"====== DateOF Birth===="+document.getElementById("FullYear").value);
					 
					document.getElementById("patientName").value = '<%= request.getParameter("patientName")%>';
					document.getElementById("episodeId").value = '<%= request.getParameter("episodeId")%>';
					document.getElementById("prescribedBy").value = '<%= request.getParameter("prescribedBy")%>';
					document.getElementById("patientCategory").value = '<%= request.getParameter("patientCategory")%>';
					document.getElementById("billingType").value = '<%= request.getParameter("billingType")%>';
					document.getElementById("age").value = '<%= request.getParameter("age")%>';
					document.getElementById("orderId").value = '<%= request.getParameter("orderID")%>';
					document.getElementById("patientStatus").value = '<%= request.getParameter("patientStatus")%>';
					
				 
					
					//Added for displaying credit card in PaymentMode bydefault
					document.getElementById('paymentMode2').value = 1001;
					paymentModeSelectInitial();changeMandotory(1001);
					
            <%	
				String remarksss = "";
                if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")) { 
                 	remarksss = request.getParameter("remarks"); %>
            <%     } %>
            <% if(request.getParameter("patientStatus")!=null && request.getParameter("patientStatus").toString().equalsIgnoreCase("Inactive")){ %>
					$('#blockedId').html("<marquee width='100%' id='marque'></marquee>");
					document.getElementById("marque").textContent = "This Patient is Blocked... Remarks:"+'<%=remarksss%>';
			<%	}if(request.getAttribute("age")!=null){ %>
					document.getElementById("age").value = '<%=request.getAttribute("age").toString()%>';
			<%	} %>
				
			<%		ArrayList<DrugsVo>  mtrlist	=	(ArrayList<DrugsVo>) request.getAttribute("formBeanDetails");
					if(mtrlist!=null && mtrlist.size()>0){
						Iterator mit = mtrlist.iterator();
						int k = 1;
						while(mit.hasNext()){
							DrugsVo childBean	=	(DrugsVo)mit.next(); %>
							
						<%	if(childBean!=null){%>
						     
							   
								addPharmacyRowsFromOPD('<%=childBean.getRowColor()%>');
							<%	if(childBean.getMaterialNo()!=null){  %>
									document.getElementById("drugsId<%=k%>").value	 				 =	'<%=childBean.getMaterialNo()%>';
							<%	}if(childBean.getMaterialName()!=null){  %>
									document.getElementById("drugName<%=k%>").value					 =	'<%=childBean.getMaterialName()%>';
							<%	}if(childBean.getGenericName()!=null){  %>
									document.getElementById("genericNameText<%=k%>").innerHTML 		 =	'<%=childBean.getGenericName()%>';
									document.getElementById("genericName<%=k%>").value				 =	'<%=childBean.getGenericName()%>';
							<%	}if(childBean.getBatchNo()!=null){  %>
									document.getElementById("batchNoText<%=k%>").innerHTML	         =	'<%=childBean.getBatchNo()%>';
									document.getElementById("batchNo<%=k%>").value	 				 =	'<%=childBean.getBatchNo()%>';
							<%	}if(childBean.getExpDate()!=null){  %>
									document.getElementById("expDateText<%=k%>").innerHTML			 =	'<%=childBean.getExpDate()%>';
									document.getElementById("expDate<%=k%>").value					 =	'<%=childBean.getExpDate()%>';
							<%	}if(childBean.getPrice()!=null){  %>
									document.getElementById("mrpText<%=k%>").innerHTML				 =	'<%=childBean.getPrice()%>';
									document.getElementById("mrp<%=k%>").value						 =	'<%=childBean.getPrice()%>';
							<%	}if(childBean.getLocation()!=null){  %>
									document.getElementById("locationText<%=k%>").innerHTML				 =	'<%=childBean.getLocation()%>';
									document.getElementById("location<%=k%>").value						 =	'<%=childBean.getPlant()%>';		
									$("#locationText<%=k%>").addClass("locBorder");		
							<%	}if(childBean.getQuantity()!=null){  %>
									//document.getElementById("modifyDrug<%=k%>").disabled			 =	true;
									//document.getElementById("resetDrug<%=k%>").disabled				 =	true;
									document.getElementById("drugStockText<%=k%>").innerHTML		 =	parseInt('<%=childBean.getQuantity()%>');
									document.getElementById("drugStock<%=k%>").value				 =	parseInt('<%=childBean.getQuantity()%>');
							<%	}if(childBean.getQuantityOrdered()!=null){  %>
									document.getElementById("drugQtyText<%=k%>").value				 =	'<%=childBean.getQuantityOrdered()%>';
									document.getElementById("drugQty<%=k%>").value					 =	'<%=childBean.getQuantityOrdered()%>';
								<%	if(childBean.getDosage()!=null && childBean.getDosage().equals("ADVBYDOC") ){	%>
										document.getElementById("drugQtyText<%=k%>").readOnly		 =	 true;
										document.getElementById("drugQtyText<%=k%>").onchange		 =	 function(){manageOrderedQuant(this.value,'<%=k%>')};	
								<%	}	%>
							<%	}if(childBean.getChangedQty()!=null && childBean.getChangedQty()!=0){  %>
									document.getElementById("modifyDrug<%=k%>").disabled			 =	true;
									//document.getElementById("resetDrug<%=k%>").disabled				 =	true;
									document.getElementById("issueQtyText<%=k%>").value				 =	'<%=childBean.getChangedQty()%>';
									document.getElementById("issueQty<%=k%>").value					 =	'<%=childBean.getChangedQty()%>';
							<%	}if(childBean.getReasonForChange()!=null){  %>
									document.getElementById("reasonForChange<%=k%>").value			 =	'<%=childBean.getReasonForChange()%>';
							<%	}if(childBean.getDescription()!=null){  
									String desc	=	"";
									desc	=	childBean.getDescription().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
									var note = "<%=desc%>";
									while(note.indexOf('<br>') !== -1) {
										note = note.replace('<br>', '\n');
									}
									while(note.indexOf('<br/>') !== -1) {
										note = note.replace('<br/>', '\n');
									}
									document.getElementById("drugInstruction<%=k%>").value			 =	note;
							<%	}if(childBean.getDosageDetails()!=null){  %>
									document.getElementById("dosageDetails<%=k%>").value			 =	'<%=childBean.getDosageDetails()%>';
							<%	}if(childBean.getPlant()!=null){  %>
									document.getElementById("locationId<%=k%>").value				 =	'<%=childBean.getPlant()%>';
									//alert("*varss***"+document.getElementById("locationId<%=k%>").value);
							<%	}if(childBean.getStorageLoc()!=null){  %>
									document.getElementById("storeId<%=k%>").value					 =	'<%=childBean.getStorageLoc()%>';
							<%	}if(childBean.getDate()!=null){  %>
									//document.getElementById("generatedDate<%=k%>").value			 =	'<%=childBean.getDate()%>';
							<%	}if(childBean.getVatPer()!=null && !childBean.getVatPer().equals("")){  %>
									document.getElementById('vatText<%=k%>').innerHTML 				 =	'<%=childBean.getVatPer()%>';
									document.getElementById('vat<%=k%>').value	 					 =	'<%=childBean.getVatPer()%>';
							<%	}%>
								
								var orderQtyTxt	=	document.getElementById('drugQtyText<%=k%>').value;
								var issueQtyTxt	=	document.getElementById('issueQtyText<%=k%>').value;
								if(!isNaN(orderQtyTxt) && orderQtyTxt!=null && orderQtyTxt!="" && !isNaN(issueQtyTxt) && issueQtyTxt!=null && issueQtyTxt!=""){
									var confrmQty	=	parseInt(orderQtyTxt) - parseInt(issueQtyTxt);
									document.getElementById('drugCfrmQty<%=k%>').value	=	'0';
									document.getElementById('balQty<%=k%>').value	=	confrmQty;
									var tot = parseFloat(document.getElementById('mrp<%=k%>').value) * parseInt(document.getElementById('drugCfrmQty<%=k%>').value);
									document.getElementById('drugAmount<%=k%>').value	=	parseFloat(0);
								}										
							<% 	if(childBean.getConfirmQty()!=null){	%>
									document.getElementById('drugCfrmQty<%=k%>').value	=		'<%=childBean.getConfirmQty()%>';
									calculateOPDLineAmount('<%=k%>');
							<%	}k++;
								
							}
						}
					}
				}%>
			}
			
			function addPharmacyRowsFromOPD(color) {
				var tbl 		= 	document.getElementById('pharmacyTbl');
				tbl.style.width	=	'150%';
				var lastRow 	= 	tbl.rows.length;
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration 	= 	lastRow;
				var row 		= 	tbl.insertRow(lastRow);  
				
				if(color!=""){
					row.setAttribute('bgColor',color);
				}
				
				var cell0 		= 	row.insertCell(0);
				var el0 		= 	document.createElement('input');
				el0.type 		= 	'Checkbox';
				el0.name 		= 	'pharmacyCheck' + iteration;
				el0.id 			= 	'pharmacyCheck' + iteration;
				el0.onclick		=	function(){getTotOPDAmount(iteration) };
				cell0.appendChild(el0);
				
				var el101 		= 	document.createElement('Input') ;
				el101.type		=	'hidden';
				el101.name 		= 	'documentId' + iteration;
				el101.id 		= 	'documentId' + iteration;
				cell0.appendChild(el101);
				
				var el111 		= 	document.createElement('Input') ;
				el111.type		=	'hidden';
				el111.name 		= 	'locationId' + iteration;
				el111.id 		= 	'locationId' + iteration;
				cell0.appendChild(el111);				
				
				var el102 		= 	document.createElement('Input') ;
				el102.type		=	'hidden';
				el102.name 		= 	'storeId' + iteration;
				el102.id 		= 	'storeId' + iteration;
				cell0.appendChild(el102);
				
				var el103 		= 	document.createElement('Input') ;
				el103.type		=	'hidden';
				el103.name 		= 	'movementType' + iteration;
				el103.id 		= 	'movementType' + iteration;
				cell0.appendChild(el103);
				
				var cell1 		=	row.insertCell(1);
				var el01=document.createElement("div");
				el01.id="gSno"+iteration;
				el01.name="gSno"+iteration;
				var textNode = document.createTextNode(iteration);
				el01.appendChild(textNode);
				cell1.appendChild(el01);
				var el11 		= 	document.createElement('input');
				el11.type 		= 	'hidden';
				el11.name 		= 	'drugsId' + iteration;
				el11.id 		= 	'drugsId' + iteration;
				el11.setAttribute('class','input_field_text');
				cell1.appendChild(el11);	
				
				var el112 		= 	document.createElement('Input') ;
				el112.type		=	'hidden';
				el112.name 		= 	'changedDrugId' + iteration;
				el112.id 		= 	'changedDrugId' + iteration;
				cell1.appendChild(el112);
				
				var el113 		= 	document.createElement('Input') ;
				el113.type		=	'hidden';
				el113.name 		= 	'changedQnty' + iteration;
				el113.id 		= 	'changedQnty' + iteration;
				cell1.appendChild(el113);
				
			
				var cell2 		=	row.insertCell(2);
				var el2 		= 	document.createElement('input');
				el2.type 		= 	'text';
				el2.name 		= 	'drugName' + iteration;
				el2.id 			= 	'drugName' + iteration;
				el2.setAttribute('class','input_field_text');
				//el2.value		=	drugsName;
				el2.setAttribute("readOnly","true");
				el2.setAttribute('class','input_field_large validate[required]');
				cell2.appendChild(el2);	
				
				
				var cell3 		=	row.insertCell(3);
				var el23        =   document.createElement("div");
				el23.id			=	"genericNameText"+iteration;
				el23.name		=	"genericNameText"+iteration;
				var textNode	=   document.createTextNode(iteration);
				el23.appendChild(textNode);
				cell3.appendChild(el23);
				var el3 		= 	document.createElement('input');
				el3.type 		= 	'hidden';
				el3.name 		= 	'genericName' + iteration;
				el3.id 			= 	'genericName' + iteration;
				cell3.appendChild(el3);	
				
				
				var cell4 		=	row.insertCell(4);
				var el14		= 	document.createTextNode('');
				cell4.appendChild(el14); 
				var el4 		= 	document.createElement('input');
				el4.type 		= 	'hidden';
				el4.name 		= 	'scheduled' + iteration;	
				el4.id 			= 	'scheduled' + iteration;
				el4.setAttribute('class','input_field_text');
				cell4.appendChild(el4);	
				
				var cell5 		=	row.insertCell(5);
				var el15        =   document.createElement("div");
				el15.id			=	"batchNoText"+iteration;
				el15.name		=	"batchNoText"+iteration;
				cell5.appendChild(el15);
				var el5 		= 	document.createElement('input');
				el5.type 		= 	'hidden';
				el5.name 		= 	'batchNo' + iteration;
				el5.id 			= 	'batchNo' + iteration;
				cell5.appendChild(el5);	
				
				var cell6 		=	row.insertCell(6);
				var el16        =	document.createElement("div");
				el16.id			=	"expDateText"+iteration;
				el16.name		=	"expDateText"+iteration;
				cell6.appendChild(el16);
				var el6 		= 	document.createElement('input');
				el6.type 		= 	'hidden';
				el6.name 		= 	'expDate' + iteration;
				el6.id 			= 	'expDate' + iteration;
				el6.setAttribute('class','input_field_text');
				cell6.appendChild(el6);	
				
				var cell7 		=	row.insertCell(7);
				var el17		=	document.createElement("div");
				el17.id			=	"mrpText"+iteration;
				el17.name		=	"mrpText"+iteration;
				var textNode	= 	document.createTextNode('');
				el17.appendChild(textNode);
				cell7.appendChild(el17);
				var el7 		= 	document.createElement('input');
				el7.type 		= 	'hidden';
				el7.name 		= 	'mrp' + iteration;
				el7.id 			= 	'mrp' + iteration;
				el7.setAttribute('class','input_field_text');
				cell7.appendChild(el7);	
				
				var cell70 		=	row.insertCell(8);
				var el170		=	document.createElement("div");
				el170.id			=	"locationText"+iteration;
				el170.name		=	"locationText"+iteration;
				var textNode	= 	document.createTextNode('');
				el170.appendChild(textNode);
				cell70.appendChild(el170);
				var el71 		= 	document.createElement('input');
				el71.type 		= 	'hidden';
				el71.name 		= 	'location' + iteration;
				el71.id 		= 	'location' + iteration;
				el71.setAttribute('class','input_field_text');
				cell70.appendChild(el71);	

				/* var cell8 		=	row.insertCell(8);
				cell8.style		=	'display:none';
				var el18		=	document.createElement("div");
				el18.id			=	"vatText"+iteration;
				el18.name		=	"vatText"+iteration;
				var textNode 	= 	document.createTextNode('');
				el18.appendChild(textNode);
				cell8.appendChild(el18);
				var el8 		= 	document.createElement('input');
				el8.type 		= 	'hidden';
				el8.name 		= 	'vat' + iteration;
				el8.id 			= 	'vat' + iteration;
				el8.setAttribute('class','input_field_text');
				cell8.appendChild(el8);	
				var el8h 		= 	document.createElement('input');
				el8h.type 		= 	'hidden';
				el8h.name 		= 	'vatAmt' + iteration;
				el8h.id 		= 	'vatAmt' + iteration;
				el8h.setAttribute('class','input_field_text');
				cell8.appendChild(el8h);	
 */				
				var cell9 		=	row.insertCell(9);
				var el19		=	document.createElement("div");
				el19.id			=	"drugStockText"+iteration;
				el19.name		=	"drugStockText"+iteration;
				var textNode	= 	document.createTextNode('');
				el19.appendChild(textNode);
				cell9.appendChild(el19);
				var el9 		= 	document.createElement('input');
				el9.type 		= 	'hidden';
				el9.name 		= 	'drugStock' + iteration;
				el9.id 			= 	'drugStock' + iteration;
				el9.setAttribute('class','input_field_text');
				cell9.appendChild(el9);	
				
				var cell10 		=	row.insertCell(10);
				var el110		=	document.createElement('input');
				el110.type		=	'text';
				el110.id		=	"drugQtyText"+iteration;
				el110.name		=	"drugQtyText"+iteration;
				el110.style.width=	'100%';
				el110.setAttribute("readOnly","true");
				el110.setAttribute('class','input_field_text validate[custom[amount],maxSize[5]]');
				cell10.appendChild(el110);
				var el10		= 	document.createElement('input');
				el10.type 		= 	'hidden';
				el10.name 		= 	'drugQty' + iteration;
				el10.id 		= 	'drugQty' + iteration;
				el10.setAttribute('class','input_field_text');
				cell10.appendChild(el10);	
				
				
				var cell101		=	row.insertCell(11);
				cell101.style	=	'display:none';
				var el1101		=	document.createElement('input');
				el1101.type		=	'text';
				el1101.id		=	"issueQtyText"+iteration;
				el1101.name		=	"issueQtyText"+iteration;
				el1101.setAttribute("readOnly","true");
				el1101.style.width=	'100%';
				el1101.value		=	0;
				el1101.setAttribute('class','input_field_text validate[custom[amount]]');
				cell101.appendChild(el1101);
				var el101		= 	document.createElement('input');
				el101.type 		= 	'hidden';
				el101.name 		= 	'issueQty' + iteration;
				el101.id 		= 	'issueQty' + iteration;
				el101.setAttribute('class','input_field_text');
				cell101.appendChild(el101);	
				
				
				var cell11 		=	row.insertCell(12);
				var el11 		= 	document.createElement('input');
				el11.type 		= 	'text';
				el11.name 		= 	'drugCfrmQty' + iteration;
				el11.id 		= 	'drugCfrmQty' + iteration;
				el11.style.width=	'100%';
				el11.setAttribute('class','input_field_text validate[required,custom[amount],maxSize[4]]');
				el11.onchange	= 	function(){calculateOPDLineAmount(iteration)};
				cell11.appendChild(el11);	

				var cell12		=	row.insertCell(13);
				var el12    	= 	document.createElement('input');
				el12.type 		= 	'text';
				el12.name 		= 	'balQty' + iteration;
				el12.id 		= 	'balQty' + iteration;
				el12.style.width=	'100%';
				el12.setAttribute("readOnly","true");
				el12.setAttribute('class','input_field_text validate[custom[amount]]');
				cell12.appendChild(el12);	
				
				var cell13		=	row.insertCell(14);
				var el13    	= 	document.createElement('input');
				el13.type 		= 	'text';
				el13.name 		= 	'drugAmount' + iteration;
				el13.id 		= 	'drugAmount' + iteration;
				el13.style.width=	'100%';
				el13.setAttribute("readOnly","true");
				el13.setAttribute('class','input_field_text validate[custom[amount]]');
				cell13.appendChild(el13);	
				
				var cell121 	= 	row.insertCell(15);
				var el121 		= 	document.createElement('input') ;
				el121.type		=	'text';
				el121.name 		= 	'discountPer' + iteration;
				el121.id 		= 	'discountPer' + iteration;
				el121.size		=	3;
				el121.className	=	'input_field_text validate[custom[amount]]';
				el121.onchange	=	function(){calculateDiscAmount(iteration)};
				cell121.appendChild(el121);	
				
				var cell131 	= 	row.insertCell(16);
				var el131 		= 	document.createElement('input') ;
				el131.type		=	'text';
				el131.name 		= 	'discAmnt' + iteration;
				el131.id 		= 	'discAmnt' + iteration;
				el131.size		=	3;
				el131.className	=	'input_field_text validate[custom[amount]]';
				el131.onchange	=	function(){calculateDiscAmount2(iteration)};
				//el131.setAttribute("readOnly","false");
				cell131.appendChild(el131);
				
				var cell14 		= 	row.insertCell(17);
				var el14 		= 	document.createElement('textarea'); 
				el14.type		=	'textarea';
				el14.name		=	'reasonForChange'+iteration;
				el14.id			=	'reasonForChange'+iteration;
				el14.style.width=	'100%';
				el14.rows		=	"2";
				el14.cols		=	"50";
				el14.setAttribute('class','input_field_medium validate[maxSize[999]]');
				cell14.appendChild(el14);
				
				var cell15 		= 	row.insertCell(18);
				var el15 		= 	document.createElement('textarea'); 
				el15.type		=	'textarea';
				el15.name		=	'drugInstruction'+iteration;
				el15.id			=	'drugInstruction'+iteration;
				el15.style.width=	'100%';
				el15.rows		=	"2";
				el15.cols		=	"50";
				el15.setAttribute("readOnly","true");
				cell15.appendChild(el15);
				
				
				var cell16 		= 	row.insertCell(19);
				var el16 		= 	document.createElement('textarea'); 
				el16.type		=	'textarea';
				el16.name		=	'dosageDetails'+iteration;
				el16.id			=	'dosageDetails'+iteration;
				el16.style.width=	'100%';
				el16.rows		=	"2";
				el16.cols		=	"50";
				el16.setAttribute("readOnly","true");
				cell16.appendChild(el16);
				
				/*var cell17 		= 	row.insertCell(20);
				var el17 		= 	document.createElement('input'); 
				el17.type		=	'text';
				el17.name		=	'generatedDate'+iteration;
				el17.id			=	'generatedDate'+iteration;
				el17.setAttribute("readOnly","true");
				cell17.appendChild(el17);*/
				
				var cell18 		= row.insertCell(20);
				var el18 		= document.createElement('input');
				el18.type		= "button";
				el18.name 		= 'modifyDrug'+ iteration;
				el18.id 		= 'modifyDrug'+ iteration;
				el18.value 		=  'M';
				el18.onclick	=  function(){ PopupCenter('changeDrugsMaterial.jsp?iteration='+iteration,'111',835,650,'search')};
				cell18.appendChild(el18);
				
				/*var cell19		= row.insertCell(22);
				var el19 		= document.createElement('input');
				el19.type		= "button";
				el19.name		= 'resetDrug'+ iteration;
				el19.id 		= 'resetDrug'+ iteration;
				el19.value 		=  'R';
				//el19.onclick	=  function(){ resetChangedDrugNameresetChangedDrugName(changedDrugIdTemp,iteration);};
				cell19.appendChild(el19);*/
				
				document.saveForm.pharmacyTblLength.value				=	iteration;
				$('#saveForm').validationEngine('hide');	
			}
			
			function manageOrderedQuant(val,iteration){
				//alert('val----'+val+'------------it----------'+iteration);
				if(isNaN(val) || val=="" || val=="0"){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Pharmacy Stock Issue', 
						message:  'Please Enter A Valid Number', 
						timeout:   2000 
					});
					document.getElementById("drugQtyText"+iteration).value	=	document.getElementById("drugQty"+iteration).value;
					return false;
				}
				var matId	=	document.getElementById("drugsId"+iteration).value;
				var tbllen 	= 	document.saveForm.pharmacyTblLength.value;
				for(var i=1;i<=tbllen;i++){
					if(document.getElementById("drugsId"+i).value==matId){
						document.getElementById("drugQtyText"+i).value	=	val;
						document.getElementById("drugQty"+i).value		=	val;
						var issueQty	=	document.getElementById("issueQtyText"+i).value;
						document.getElementById("balQty"+i).value	=	parseInt(val)-parseInt(issueQty);
					}	
				}
			}
			
			
			function calculateOPDLineAmount(iteration) {//on change of drug amount
				
				$('#paymentModeId').removeClass('validate[required]');
				$('#recAmt').removeClass('validate[required,custom[amount],maxSize[15]]');
				
				if(document.getElementById("mrp"+iteration).value=="" || document.getElementById("drugCfrmQty"+iteration).value==""){
					
					document.getElementById('drugAmount'+iteration).value	=	"";
					document.getElementById('discountPer'+iteration).value	=	"";
					document.getElementById('discAmnt'+iteration).value		=	"";
					document.getElementById('drugCfrmQty'+iteration).value	=	"0";
					//document.getElementById('balQty'+iteration).value		=	document.getElementById('drugQty'+iteration).value-document.getElementById('issueQty'+iteration).value;
					updateBalanceQuantity(iteration);
					document.getElementById('pharmacyCheck'+iteration).checked	=	false;
					getTotOPDAmount(iteration);
					return;
				}
				else{
					
					if(isNaN(document.getElementById("drugCfrmQty"+iteration).value)){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Pharmacy Stock Issue', 
							message:  'Please Enter A Valid Number', 
							timeout:   2000 
						});
						
						document.getElementById('drugCfrmQty'+iteration).value	=	"";
						document.getElementById('drugAmount'+iteration).value	=	"";
						//document.getElementById('balQty'+iteration).value		=	document.getElementById('drugQty'+iteration).value-document.getElementById('issueQty'+iteration).value;
						updateBalanceQuantity(iteration);
						document.getElementById('pharmacyCheck'+iteration).checked	=	false;
						getTotOPDAmount(iteration);
						return false;
					}else{
						
						var mrp		=	document.getElementById("mrp"+iteration).value;
						var quant	=	document.getElementById("drugCfrmQty"+iteration).value;
						
						if(parseInt(quant)<=parseInt(document.getElementById('drugStock'+iteration).value)){
							//alert("itereation41");
							var exceedFlag	=	checkOtherBatchesQuant(iteration);
							if(exceedFlag=="0" && (parseInt(quant)<=parseInt(document.getElementById('drugQty'+iteration).value))){
								
								document.getElementById('drugAmount'+iteration).value	=	(parseFloat(mrp) * parseInt(quant)).toFixed(2);
								//document.getElementById('balQty'+iteration).value		=	document.getElementById('drugQty'+iteration).value-(document.getElementById('issueQty'+iteration).value+quant);
								updateBalanceQuantity(iteration);
								calculateDiscAmount(iteration);
								document.getElementById('pharmacyCheck'+iteration).checked	=	true;
								getTotOPDAmount(iteration);
								
							}else{
								
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Pharmacy Stock Issue', 
									message:  'Quantity should not exceed ordered quantity ', 
									timeout:   2000 
								});
								document.getElementById('drugCfrmQty'+iteration).value	=	"";
								document.getElementById('drugAmount'+iteration).value	=	"";
								document.getElementById('discountPer'+iteration).value	=	"";
								document.getElementById('discAmnt'+iteration).value		=	"";
								//document.getElementById('balQty'+iteration).value		=	document.getElementById('drugQty'+iteration).value-document.getElementById('issueQty'+iteration).value;
								updateBalanceQuantity(iteration);
								document.getElementById('pharmacyCheck'+iteration).checked	=	false;
								getTotOPDAmount(iteration);
								return false;
							}
						}else{
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Pharmacy Stock Issue', 
								message:  'Quantity should not exceed stock ', 
								timeout:   2000 
							});
							document.getElementById('drugCfrmQty'+iteration).value	=	"";
							document.getElementById('drugAmount'+iteration).value	=	"";
							document.getElementById('discountPer'+iteration).value	=	"";
							document.getElementById('discAmnt'+iteration).value		=	"";
							//document.getElementById('balQty'+iteration).value		=	document.getElementById('drugQty'+iteration).value-document.getElementById('issueQty'+iteration).value;
							updateBalanceQuantity(iteration);
							document.getElementById('pharmacyCheck'+iteration).checked	=	false;
							getTotOPDAmount(iteration);
							return false;
						}
					}
					
				}
				$('#paymentModeId').addClass('validate[required]');
				$('#recAmt').addClass('validate[required,custom[amount],maxSize[15]]');
				$('#saveForm').validationEngine('hide');
			}
			
			function checkOtherBatchesQuant(iteration){
				
				var tbllen 		= 	document.saveForm.pharmacyTblLength.value;
				var matId		=	document.getElementById("drugsId"+iteration).value;
				var orderedQty	=	document.getElementById("drugQty"+iteration).value;
				var issuedQty	=	document.getElementById("issueQty"+iteration).value;
				var remainQty		=	orderedQty-issuedQty;
				var totalQty	=	0;
				for(var i=1;i<=tbllen;i++){
					if(document.getElementById("drugsId"+i).value==matId){
						if(document.getElementById("drugCfrmQty"+i).value!=""){
							totalQty	=	parseInt(totalQty)	+	parseInt(document.getElementById("drugCfrmQty"+i).value);
						}
					}	
				}
				if(parseInt(totalQty) > parseInt(remainQty)){
					document.getElementById("drugCfrmQty"+iteration).value	=	"";
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Pharmacy Stock Issue', 
						message:  'Quantity should not exceed stock ', 
						timeout:   2000 
					});
					return "1";
				}else{
					return "0";
				}
			}
			
			function updateBalanceQuantity(iteration){
				var tbllen 		= 	document.saveForm.pharmacyTblLength.value;
				var matId		=	document.getElementById("drugsId"+iteration).value;
				var orderedQty	=	document.getElementById("drugQty"+iteration).value;
				var issuedQty	=	document.getElementById("issueQty"+iteration).value;
				var remQty		=	orderedQty-issuedQty;
				var totalQty	=	0;
				for(var i=1;i<=tbllen;i++){
					if(document.getElementById("drugsId"+i).value==matId){
						if(document.getElementById("drugCfrmQty"+i).value!=""){
							totalQty	=	parseInt(totalQty)	+	parseInt(document.getElementById("drugCfrmQty"+i).value);
						}
					}	
				}
				for(var i=1;i<=tbllen;i++){
					if(document.getElementById("drugsId"+i).value==matId){
						document.getElementById("balQty"+i).value	=	parseInt(remQty)-parseInt(totalQty);
					}	
				}
			}
			
			function calculateDiscAmount(iteration){//on change of line item discounts percentage
				if(document.getElementById('discountPer'+iteration).value >100){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Pharmacy Stock Issue', 
						message:  'Discount should not be greater than 100%', 
						timeout:   2000 
					});
					document.getElementById('discountPer'+iteration).value	=	"";
					document.getElementById('discAmnt'+iteration).value		=	"";
					document.getElementById('disc').value					=	"";
					document.getElementById('discAmt').value				=	"";
					document.getElementById('disc').readOnly				=	false;
					document.getElementById('discAmt').readOnly				=	false;
					totalAmountOPDCalculation();
				}else{
					if(document.getElementById('drugCfrmQty'+iteration).value=="" ){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Pharmacy Stock Issue', 
							message:  'Please Enter Quantity', 
							timeout:   2000 
						});
						document.getElementById('discountPer'+iteration).value	=	"";
						document.getElementById('discAmnt'+iteration).value		=	"";
					}else{
						if(document.getElementById('discountPer'+iteration).value!=""){
							var disamt	=	(parseFloat(document.getElementById('drugAmount'+iteration).value)*parseFloat(document.getElementById('discountPer'+iteration).value))/100;
							if(!isNaN(disamt) && disamt != ''){
								document.getElementById('discAmnt'+iteration).value	=	(disamt).toFixed(2);
								document.getElementById("discAmt").readOnly=true;
								document.getElementById("disc").readOnly=true;
								totalAmountOPDCalculation();
							}else{
								document.getElementById('discAmnt'+iteration).value	='';
								totalAmountOPDCalculation();
							}
						}else{
							var disamt	=	(parseFloat(document.getElementById('drugAmount'+iteration).value)*parseFloat(document.getElementById('discountPer'+iteration).value))/100;
							if(!isNaN(disamt) && disamt != ''){
								document.getElementById('discAmnt'+iteration).value	=	(disamt).toFixed(2);
								document.getElementById("discAmt").readOnly=true;
								document.getElementById("disc").readOnly=true;
								totalAmountOPDCalculation();
							}else{
								document.getElementById('discountPer'+iteration).value="";
								document.getElementById('discAmnt'+iteration).value	=	"";
								totalAmountOPDCalculation();
							}
						}
					}
				}
			}
			function calculateDiscAmount2(iteration){//on change of line item discounts percentage
				//alert("calculateDiscAmount2"+iteration);
				var drugAmount	=	document.getElementById('drugAmount'+iteration).value;
				var discountAmt =	document.getElementById('discAmnt'+iteration).value;
				if(parseFloat(discountAmt)>parseFloat(drugAmount)){
					//alert("--------1111111111--------");
					jQuery.blockUI( { 
							theme:     true, 
							title:    'Pharmacy Stock Issue', 
							message:  'Discount Amount should not be greater than Amount', 
							timeout:   2000 
						});
						document.getElementById('discountPer'+iteration).value	=	"";
						document.getElementById('discAmnt'+iteration).value		=	"";
						totalAmountOPDCalculation();
						//document.getElementById("discAmt").value='';
						//document.getElementById("disc").value='';
				}else{
					//alert("--------2222---------");
					if(document.getElementById('drugCfrmQty'+iteration).value=="" ){
						//alert("------------3333----------");
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Pharmacy Stock Issue', 
							message:  'Please Enter Quantity', 
							timeout:   2000 
						});
						document.getElementById('discountPer'+iteration).value	=	"";
						document.getElementById('discAmnt'+iteration).value		=	"";
					}else{
						//alert("--------------44444------------");
						//if(document.getElementById('discountPer'+iteration).value==""){
							//alert("-----------555555---------");
							var perce	=((100)*(parseFloat(document.getElementById('discAmnt'+iteration).value)/parseFloat(document.getElementById('drugAmount'+iteration).value)));
							if(!isNaN(perce) && perce != ''){
							document.getElementById('discountPer'+iteration).value	=	(perce).toFixed(2);
								document.getElementById("discAmt").readOnly=true;
								document.getElementById("disc").readOnly=true;
								totalAmountOPDCalculation();
							}else{
								document.getElementById('discAmnt'+iteration).value	='';
								document.getElementById('discountPer'+iteration).value	='';
								totalAmountOPDCalculation();
							}
						//}
					}
				}
			}
			function getTotOPDAmount(line) {//on click of checkbox	
				var flag		=	"false";
				var tbllen 		= 	document.saveForm.pharmacyTblLength.value;
				var opdTableDisplay	=	0;
				if(document.getElementById('pharmacyCheck'+line).checked) {
					if( isNaN(document.getElementById('drugCfrmQty'+line).value) || document.getElementById('drugCfrmQty'+line).value == "" || document.getElementById('drugCfrmQty'+line).value == "0" ) {
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Pharmacy Stock Issue', 
							message:  'Enter Quantity', 
							timeout:   2000 
						});
						document.getElementById('pharmacyCheck'+line).checked	=	false;
						totalAmountOPDCalculation();
						return false;
					}else{
						document.getElementById('paymentTbl').style.display		=	"table";
						totalAmountOPDCalculation();						
					}
				}else{
					for (i=1;i<=tbllen;i++){					
						if(document.getElementById('pharmacyCheck'+i).checked) {
							flag="true";
						}
					}
					if(flag=="false"){
						document.getElementById('paymentTbl').style.display		=	"none";
						document.getElementById('disc').value		=	'';
						document.getElementById('discAmt').value 	=	'';
						document.getElementById('bal').value		=	'';
						document.getElementById('recAmt').value		=	'';	
						document.getElementById('totAmount').value	=	'';
						document.getElementById('netAmt').value		=	'';
						document.getElementById('amt2').value		=	'';
						document.getElementById('vat').value		=	'';
					}else{
						totalAmountOPDCalculation();
					}
				}	
			}
			
			function totalAmountOPDCalculation() {
				var tbllen 		= 	document.saveForm.pharmacyTblLength.value;
				document.getElementById('totAmount').value 				=	0;
				var totDiscAmt=0;
				var totAmt=0;
				var totVatAmt=0;
				var tableDisplay	=	0;	
				for (i=1;i<=tbllen;i++){					
					if(document.getElementById('pharmacyCheck'+i).checked) {
						var drugAmt	=	document.getElementById('drugAmount'+i).value;
						var vatPer= 0;
						if(document.getElementById('vat'+i)!=null && document.getElementById('vat'+i).value!==""){
							vatPer = document.getElementById('vat'+i).value;
						}
						var disctAmt=   document.getElementById('discAmnt'+i).value;
						if(drugAmt!=""){
							totAmt		=	parseFloat(totAmt)	+	parseFloat(drugAmt);
							if(vatPer!=""){
								var lineVat	=	((parseFloat(drugAmt) * parseFloat(vatPer))/100);
								document.getElementById("vatAmt"+i).value	=	parseFloat(lineVat).toFixed(2);
								totVatAmt	=	parseFloat(totVatAmt)	+	parseFloat(document.getElementById("vatAmt"+i).value);
							}
						}
						if(disctAmt!="" || disctAmt>0){
							totDiscAmt	=	parseFloat(totDiscAmt)	+	parseFloat(disctAmt);
						}
						tableDisplay	=	1;
					}
				}
				if(tableDisplay== 0){
					document.getElementById('paymentTbl').style.display	=	"none";
					document.getElementById('disc').value		=	'';
					document.getElementById('discAmt').value 	=	'';
					document.getElementById('bal').value		=	'';
					document.getElementById('recAmt').value		=	'';			
				}else{
					if(totAmt == 0) {
						document.getElementById('totAmount').value			=	"";
					}else{
						document.getElementById('totAmount').value	=	parseFloat(totAmt).toFixed(2);
					}
					if(totDiscAmt == 0) {
						document.getElementById('discAmt').value			=	"";
					}else{
						document.getElementById('discAmt').value	=	parseFloat(totDiscAmt).toFixed(2);
					}
					document.getElementById('netAmt').value		=	Math.round(parseFloat(totAmt).toFixed(2)-parseFloat(totDiscAmt).toFixed(2)).toFixed(2);
					document.getElementById('amt2').value		=	Math.round(parseFloat(totAmt).toFixed(2)-parseFloat(totDiscAmt).toFixed(2)).toFixed(2);
					document.getElementById('vat').value		=	parseFloat(totVatAmt).toFixed(2);
					if(document.getElementById('totAmount').value != document.getElementById('recAmt').value) {
						document.getElementById('recAmt').value				=	"";
					} 
					if(document.getElementById('bal').value!=''){
						document.getElementById('bal').value='';
					}
					GetDiscPercentage(tbllen);
				}
				
			}
			
			function GetDiscPercentage(tbllen) { //getting percentage from disc amount
			    var percentage;
				var aRow1 		= 	document.getElementById('totAmount').value;
				//var aRow2 		= 	document.getElementById('disc').value;
				document.getElementById('disc').value	=	"";
				var aRow3 		= 	document.getElementById('discAmt').value;   
				if(aRow1 !="" && aRow3!="" ) {
                  if(tbllen==1){
					 percentage = document.getElementById('discountPer1').value; 
				  }else{
					 percentage=((100)*(aRow3/aRow1)).toFixed(2); 
				  }   
				  document.getElementById('disc').value=percentage;  
				  var aRow4 = aRow1-document.getElementById('discAmt').value;
				  document.getElementById('netAmt').value=Math.round(aRow4).toFixed(2);
				  document.getElementById('amt2').value		=	Math.round(aRow4).toFixed(2);
				}
				else{
					document.getElementById('netAmt').value=Math.round(aRow1).toFixed(2);
					document.getElementById('amt2').value		=	Math.round(aRow1).toFixed(2);
				}
			}
			
			function GetOfferAmount(){
				var aRow1 = document.getElementById('totAmount').value;
				var aRow2 = document.getElementById('disc').value;
				var aRow3 = document.getElementById('discAmt').value; 
				if(document.getElementById('disc').value >100){
					var tbl   = document.getElementById('pharmacyTblLength').value;
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Pharmacy Stock Issue', 
						message:  'Discount should not be greater than 100%', 
						timeout:   2000 
					});
					document.getElementById('disc').value	            =	"";
					document.getElementById('discAmt').value		    =	"";
					for (i=1;i<=tbl;i++){
						document.getElementById('discountPer'+i).value	=	"";
					    document.getElementById('discAmnt'+i).value		=	"";
					}
				}else{
					if(aRow1 !="" && aRow2!="" && !isNaN(aRow2) )  {
						var discAmnt=parseFloat(aRow1)*(parseFloat(aRow2) /100);
						var finalAmt=parseFloat(aRow1)-parseFloat(discAmnt);
						document.getElementById('discAmt').value=parseFloat(discAmnt).toFixed(2); 
						document.getElementById('netAmt').value=Math.round(parseFloat(finalAmt)).toFixed(2);
						document.getElementById('amt2').value=	Math.round(parseFloat(finalAmt)).toFixed(2);
						GetOPDPercentage();
					}else{
						document.getElementById('discAmt').value="";
						document.getElementById('disc').value="";
						document.getElementById('netAmt').value=Math.round(parseFloat(aRow1)).toFixed(2);
						document.getElementById('amt2').value=	Math.round(parseFloat(aRow1)).toFixed(2);
						GetOPDPercentage();
					}
				}
		    }
		
		function GetOPDPercentage() { 
			//var flag = checkDiscAmt();
			//if(flag=="1"){	
				var tbl 		= 	document.getElementById('pharmacyTbl');
				var lastRow 	= 	tbl.rows.length;
				var aRow1 		= 	document.getElementById('totAmount').value;
				var aRow2 		= 	document.getElementById('disc').value;
				var aRow3 		= 	document.getElementById('discAmt').value;        
				if(aRow1 !="" && aRow3!="" && !isNaN(aRow3) ) {  
					aRow3		=	(parseFloat(aRow3)).toFixed(2);
					document.getElementById('discAmt').value	=	aRow3;
					var tempAmnt	=	parseFloat(aRow3).toFixed(2);
					var percentage=((100)*(aRow3/aRow1)).toFixed(2);        
					document.getElementById('disc').value=percentage;  
					var lastIndex	=	0;
					for(var l=1;l<lastRow;l++){
						var totla	=	0;
						if(document.getElementById('pharmacyCheck'+l).checked) {
							var d	=	document.getElementById('drugAmount'+l).value;
							var mrp = parseFloat(document.getElementById('mrp'+l).value);
							var cfrmQty	=	parseFloat(document.getElementById('drugCfrmQty'+l).value);
							lastIndex		=	l;
							if(percentage!=0 && percentage<=100){
								document.getElementById('discountPer'+l).value	= percentage;	
								document.getElementById('discAmnt'+l).value	=	((parseFloat(d) * parseFloat(percentage))/100).toFixed(2);
								tempAmnt	=	(parseFloat(tempAmnt) -	parseFloat(document.getElementById('discAmnt'+l).value)).toFixed(2); 
							}else{
								 jQuery.blockUI({ 
									theme:     true, 
									title:    'Pharmacy Stock Issue',  
									message:  'Discount should not be Zero/greater than 100%', 
									timeout:   2000 
								});
								document.getElementById('discountPer'+l).value	= 0;	
								document.getElementById('discAmnt'+l).value	=	0;
								document.getElementById("discAmt").value="";
								document.getElementById("disc").value="";
								document.getElementById("netAmt").value="";
							}
						}
					}
					if(lastIndex>0 && percentage<=100){
						document.getElementById('discAmnt'+lastIndex).value	=(parseFloat(document.getElementById('discAmnt'+lastIndex).value) + parseFloat(tempAmnt)).toFixed(2);
					}else{
						for(var l=1;l<lastRow;l++){
							document.getElementById('discAmnt'+l).value="";
						}
					}
					var aRow4 = aRow1-document.getElementById('discAmt').value;
					document.getElementById('netAmt').value=Math.round(parseFloat(aRow4)).toFixed(2);
					document.getElementById('amt2').value=	Math.round(parseFloat(aRow4)).toFixed(2);
					if(document.getElementById('recAmt').value!=null && document.getElementById('recAmt').value!=""){
						document.getElementById('bal').value=Math.round(parseFloat(aRow4)).toFixed(2)-parseFloat(document.getElementById('recAmt').value);
					}
				}
				else{
					document.getElementById('discAmt').value	=	"";
					document.getElementById('disc').value		=	"";
					for(var l=1;l<lastRow;l++){
						
						if(document.getElementById('pharmacyCheck'+l).checked) {
							document.getElementById('discAmnt'+l).value		=	"";
							document.getElementById('discountPer'+l).value	=	"";
						}	
					}	
					if(document.getElementById('recAmt').value!=null && document.getElementById('recAmt').value!=""){
						document.getElementById('bal').value=Math.round(parseFloat(aRow1)).toFixed(2)-parseFloat(document.getElementById('recAmt').value);
					}
					document.getElementById('netAmt').value=Math.round(parseFloat(aRow1)).toFixed(2);
					document.getElementById('amt2').value=	Math.round(parseFloat(aRow1)).toFixed(2);
				}
			/*}else{
				 jQuery.blockUI({ 
							theme:     true, 
							title:    'Pharmacy Stock Issue',  
							message:  'Discount Amount is more than 100%', 
							timeout:   2000 
						});
						document.getElementById("discAmt").value="";
						document.getElementById("disc").value="";
						document.getElementById("netAmt").value="";
						return false;
			}*/
		} 
			
			$(document).ready(function () {
				$('#saveForm').validationEngine();
			<%	HttpSession session1		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
				String deductedStore = "";
				if(user.getMasterStoreTbl()!= null){
					deductedStore 			= 	user.getMasterStoreTbl().getStoreDesc();%>
					document.getElementById("deductedStore").value = '<%=deductedStore%>';
			<%	}
			
		     if(request.getAttribute("formBeanDetails")!=null){ %>
		    		$("#customerType option[value='opd']").attr("selected","selected");
					displayCustomerTypeValues("opd");
					opdDrugs();
		<%		}%>
		
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   
					if(!status.equalsIgnoreCase("Drugs Saved Successfully")){	%>
							jQuery.blockUI( { 
							theme:     true, 
							title:    'Pharmacy Stock Issue', 
							message:  '<%=status%>',
							timeout:   2000 
						});
		<%			}
				}%>
				
				<%
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					String currentDate					=	sdfTime.format(resultdate);	
				%>
				
				//loadValues();
				
				var wind=""; 
				
			<%	if(request.getAttribute("printStockIssueId") != null){	
					System.out.println("-------------------------------------------------"+request.getAttribute("printStockIssueId"));
					String id = request.getAttribute("printStockIssueId").toString(); %>
					printBill('<%=id%>');
			<%	}	%>
			
			<%	if(request.getAttribute("PhrOPDPrint")!=null){
						String id = request.getAttribute("PhrOPDPrint").toString();%>
						$('<div></div>').appendTo('body')
							.html('<div><h6>Do you want to print details?</h6></div>')
							.dialog({
								modal: true, title: 'Message', zIndex: 8000, autoOpen: true,
								width: 'auto', resizable: false,
								buttons: {
									Close: function () {
										$(this).dialog("close");
									},
									Print: function () {
										
										printFilePHR('<%=id%>');
									// 	document.getElementById("printPatientId").value='<%=request.getAttribute("printPatientId")%>';
									//	document.saveForm.dispatch.value	=	'printBillOPD';
									//	$("#saveForm")[0].submit(); --%>
										$(this).dialog("close");
									}
								},
								close: function (event, ui) {
									$(this).remove();
								}
						});
			<%	}	else if(request.getAttribute("PhrOPDPrint") != null){	
				System.out.println("-------------------------------------------------"+request.getAttribute("PhrOPDPrint"));
				String id = request.getAttribute("PhrOPDPrint").toString(); %>
				print('<%=id%>');
			<%  }%>
			
			//alert("ABC");
			//paymentlinkLab();
			if(document.getElementById("abhaAddress").value =='' || document.getElementById("abhaAddress").value ==null || document.getElementById("abhaNumber").value ==''|| document.getElementById("abhaNumber").value =='null' ){
						document.getElementById('adbmM2Invoice').style.display="none";
						document.getElementById('linkAbha').style.display="none";
						
					}else{
						document.getElementById('adbmM2Invoice').style.display="inline-block";
						document.getElementById('linkAbha').style.display="inline-block";
					} 
			});
			
			function displayCustomerTypeValues(val) {
				if(val == "opd") {
					document.getElementById("opd1").style.display				=	"table-row";
					document.getElementById("opd2").style.display				=	"table-row";
					document.getElementById("opd3").style.display				=	"table-row";
					deletePharmacyRows();
					resetPaymentModeValues();
				}
				resetCustomerValues();
			}
			function print(stockId){
				 wind = window.open("Prints/Pharmacy"+stockId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				 wind.window.focus();
			}
			
			function deletePharmacyRows(){
				var tbl			=	document.getElementById('pharmacyTbl');
				var pharmacyLen = 	document.getElementById('pharmacyTbl').rows.length;
				while(pharmacyLen>1){
					tbl.deleteRow(pharmacyLen-1);
					pharmacyLen--;
				}
				document.getElementById("pharmacyTblLength").value=	"";
			}
			
			function resetPaymentModeValues() {
				/*document.getElementById("cardNo").value					=	"";
				document.getElementById("holderName").value				=	"";
				document.getElementById("cardValidityDate").value		=	"";
				document.getElementById("creditBank").value				=	"";
				document.getElementById("creditCardType").value			=	"";
				document.getElementById("approvalNo").value				=	"";
				document.getElementById("chequeNo").value				=	"";
				document.getElementById("chequeValidityDate").value		=	"";
				document.getElementById("chequeBank").value				=	"";
				document.getElementById("chequeBranch").value			=	"";*/
			}
			
			function resetCustomerValues() {
				document.getElementById("patientId").value				=	"";
				document.getElementById("patientName").value			=	"";
				document.getElementById("age").value					=	"";
				document.getElementById("prescribedBy").value			=	"";
			}
			
			var count	=	0;
			var line	=	0;
			var changedDrugIdTemp	=	null;
			var changedDrugNameTemp	=	null;
			var changedDrugQty		=	0;
			
			function  resetChangedDrugName(changedDrugIdTemp,iteration){
				document.getElementById("drugsId").value = changedDrugIdTemp;//getting drugId from the hidden value
				document.getElementById("drugQtyText"+iteration).value = changedDrugQty;//getting drugId from the hidden value
				document.getElementById("drugQtyText"+iteration).setAttribute("readOnly",true);//getting drugId from the hidden value
				document.getElementById("reasonForChange"+iteration).value='';
				//document.getElementById("reasonForChange"+iteration).setAttribute("readOnly",true);
				
				
				addRowToUpdateTable(iteration,'R');
			}
			var wind=""; 
			function printFile(customerId){
				wind = window.open("Prints/"+customerId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			
			function a(dob){
				var formStatus = $('#dateOfBirth').validationEngine('validate');
				if(!formStatus) {
					findAgeFromDOB(dob,'ageYear','ageMonth','ageDays','dateOfBirth','estimatedAge');
				}
			}
			
			function printFile() {
				var queryString 	= 	"";	
				var receiptNo		=	"";
				var pid				= 	document.getElementById("printPatientId").value;	 
				queryString 		= 	queryString +"printPatientId="+pid;   
				MM_openBrWindow('iReportPharmacyStockIssue.jsp?'+queryString,'_blank','width=750,height=900,scroll=yes');
			}
						
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			
			function saveValidate(){
				var tbllen 		= 	document.saveForm.pharmacyTblLength.value;
				var flag		=	"0";
				for (i=1;i<=tbllen;i++){
					if(document.getElementById('pharmacyCheck'+i).checked) {
						flag	=	"1";
					}
				}
				return flag;
			}
			
			function printBill(printStockIssueId){
				 wind = window.open("Prints/rptPharmacyStockIssuePaymentOPD"+printStockIssueId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				 wind.window.focus();
			}
			
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			
			function addPaymentModeRows(){
				var mlastRow=document.getElementById('multiPaymentTbl').rows.length-1;
				var tbl = document.getElementById('multiPaymentTbl');
				var lastRow = tbl.rows.length;
				// if there's no header row in the table, then iteration = lastRow + 1
				if(lastRow < 21){
			//if(lastRow < 7){
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				// create a new cell   --0 type of text field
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
							if(objOption1.value!='1006' && objOption1.value!='1007'){
								el0.options.add(objOption1)
							}
							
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
					//el1.size = '10';
					el1.className	=	"input_field_small validate[required,custom[amount]]"; 
					el1.style.display='none';
					el1.style.direction='RTL';
					el1.onblur	=	function (){amountBalance(this.value,iteration);};
					//el1.style.display='table';
					cell1.align	=	'center'
					cell1.appendChild(el1);	
				// create a new cell   --2 text field value
				var cell2 = row.insertCell(2);
				var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'holderName' + iteration;
					el2.id = 'holderName' + iteration;
					//el2.size = '40';
					el2.className	=	"input_field_medium validate[optional,custom[onlyLetterSp]]";  
					//el2.style.display='table';
					el2.style.display='none';
					cell2.align	=	'center'
					cell2.appendChild(el2);
				// create a new cell   --3 //text filed size  
				var cell3 = row.insertCell(3);
				var el3 = document.createElement('input');
					el3.type = 'text';
					el3.name = 'cardNumber' + iteration;
					el3.id = 'cardNumber' + iteration;
					//el3.size = '16';
					el3.className	=	"input_field_medium validate[optional, custom[onlyNumbers,maxSize[16]]]"; 
					//el3.style.display='table';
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
					el6.name = 'batchNumber2' + iteration;
					el6.id = 'batchNumber2' + iteration;
					//el6.size = '3';
					el6.className	=	"input_field_medium validate[optional]"; 
					//el6.style.display='table';
					el6.style.display='none';
					cell6.align	=	'center'
					cell6.appendChild(el6);
					
				var cell7 = row.insertCell(7);
				var el7 = document.createElement('input');
				el7.type = 'text';
				el7.name = 'approvalNo' + iteration;
				el7.id = 'approvalNo' + iteration;
				el7.className	=	"input_field_medium validate[required]"; 
				el7.style.display='none';
				cell7.align	=	'center'
				cell7.appendChild(el7);

				var cell71 = row.insertCell(8);
				var el71 = document.createElement('input');
				el71.type = 'text';
				el71.name = 'tid' + iteration;
				el71.id = 'tid' + iteration;
				el71.className	=	"input_field_medium validate[required,custom[onlyNumbers,minSize[3]]]"; 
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
				el11.onclick = function(){deleteRecordFromServicesTable(iteration)};
				cell11.appendChild(el11);
				
				var cell21= row.insertCell(13);
				var e20=document.createElement("input");
				e20.type='text';
				e20.name='batchNumber'+ iteration;
				e20.id='batchNumber'+ iteration;
				e20.className="input_field_medium validate[required]";
				e20.style.display='none';
				cell21.align='center';
				cell21.appendChild(e20);
				dynamicCal(iteration);
					document.getElementById("multiPaymentTblLength").value	=	lastRow;
					//alert(""+document.getElementById("paymentTblLength").value);
			}else{
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Pyament Mode', 
					message:  'Can Not Allow More Than 3 Rows ', 
					timeout:   2000 
				});
			}	
		}
		var datepickerFields = [];
			function deleteRecordFromServicesTable(index) {
				document.getElementById('rowDel' + index).onclick			=	"";
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: '150px', resizable: false, position:"top",
						buttons: {
							No: function () {
								$(this).dialog("close");
								document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
							},
							Yes: function () {
								var length=document.getElementById('multiPaymentTbl').rows.length-1;
								// Track and destroy all datepicker instances in the table before deleting the row
			                    $(".hasDatepicker").each(function() {
			                        var inputId = $(this).attr('id');
			                        datepickerFields.push(inputId);  // Store the ID of the datepicker field
			                        if ($(this).data('datepicker')) {
			                            $(this).datepicker("destroy");  // Destroy the datepicker instance
			                        }
			                    });

								document.getElementById("multiPaymentTbl").deleteRow(index);
								for(var i=index+1;i<=length;i++) {
									(function(i) {
										var j	=	i-1;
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
										document.getElementById('batchNumber' + i).id		=	'batchNumber' + j;
										document.getElementById('batchNumber' + j).name		=	'batchNumber' + j;
										document.getElementById('rowDel' + i).id			=	'rowDel' + j;
										document.getElementById('rowDel' + j).name			=	'rowDel' + j;
										document.getElementById('rowDel' + j).onclick		=	function(){deleteRecordFromServicesTable(j)};
									}(i));	
								}
								document.getElementById('multiPaymentTblLength').value		=	length-1;
								if(document.getElementById('multiPaymentTblLength').value == 0) {
									document.getElementById("multiPaymentTbl").style.display ="none";
								}
								   // Reinitialize the datepicker only for relevant elements
			                    initializeDatepickers();
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('multiPaymentTblLength').value != 0){
								document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
							}
						}
					});
			}

			function initializeDatepickers() {
			    // Loop through the stored datepicker fields and reinitialize the datepicker on those fields
			    datepickerFields.forEach(function(inputId) {
			        var inputElement = document.getElementById(inputId);
			        if (inputElement) {
			            var $input = $(inputElement);

			            // Destroy existing datepicker instance only if it exists
			            if ($input.data('datepicker')) {
			                $input.datepicker("destroy");
			            }
					  // Reinitialize datepicker with start date from today
			            $input.datepicker({
			                format: "dd-mm-yyyy",   
			                autoclose: true,        // Close calendar after selection
			                todayHighlight: true,   // Highlight today's date
			                 minDate: 0         // Disable past dates
			            });
						// Ensure it updates to today to avoid undefined issues
			            //$input.datepicker("setDate", new Date());
			        }
			    });
				// Clear the stored datepicker fields after initialization
			    datepickerFields = [];
			}
			function checkAmountBalance(value){
				var tbl = document.getElementById('multiPaymentTbl');
				var lastRow = tbl.rows.length;
				var recvingAmt = parseFloat(document.getElementById("recAmt").value);
				var rowamt=0.00;
				var amt= value;
				for(var i=3;i<lastRow;i++){
					rowamt = document.getElementById("amt"+i).value;
				}
				var remain		=	amt-rowamt;
				var remainAmt   =  recvingAmt-amt;
				if(remain >0){
					for(var i=3;i<lastRow;i++){
						document.getElementById("amt"+i).value="";
					}
				}
				if(remainAmt>0){
					for(var i=3;i<lastRow;i++){
						document.getElementById("amt"+i).value=remainAmt;
						break;
					}
				}
				if(value>recvingAmt){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Pharmacy Stock Issue', 
						message:  'Entered Amount is more than Receiving Amount', 
						timeout:   2000 
					});
					document.getElementById("amt2").value="";
				}
				
			}
			function amountBalance(value,iteration){
				var tbl = document.getElementById('multiPaymentTbl');
				var lastRow = tbl.rows.length;
				var amt=0.00;
				var recvingAmt = parseFloat(document.getElementById("recAmt").value);
				var netAmt = parseFloat(document.getElementById("netAmt").value);
				for(var i=3;i<lastRow;i++){
					if(recvingAmt>0){
						if(document.getElementById("amt"+i).value !=''){
							amt	=	amt	+	parseFloat(document.getElementById("amt"+i).value);
						}
						var payingAmt	=	parseFloat(document.getElementById("recAmt").value);
						var remain		=	payingAmt	-	amt;
						if(remain >0){
							document.getElementById("amt2").value	=	parseFloat(remain).toFixed(2);
						}else if(payingAmt<amt){
							var finalAmt = payingAmt-amt;
							jQuery.blockUI({ 
									theme:     true, 
									title:    'Pharmacy Stock Issue', 
									message:  'Entered Amount is more than Receiving Amount', 
									timeout:   2000 
								});
							for(var i=3;i<lastRow;i++){
								document.getElementById("amt"+i).value ='';
							}
							if(!isNaN(payingAmt)){
								document.getElementById("amt2").value	=	payingAmt;
							}else{
								document.getElementById("amt2").value	= netAmt;
							}
							
						}else{
							document.getElementById("amt2").value	=	0.0;
						}
					}else{
						jQuery.blockUI({ 
									theme:     true, 
									title:    'Pharmacy Stock Issue', 
									message:  'Please Enter Recieving Amount', 
									timeout:   2000 
								});
						document.getElementById("amt"+i).value	=	0.00;
					}
				}
				/*for(var i=3;i<lastRow;i++){
					if(document.getElementById("amt"+i).value !=''){
						amt	=	amt	+	parseFloat(document.getElementById("amt"+i).value);
					}	
				}
				var payingAmt	=	parseFloat(document.getElementById("netAmt").value);
				var remain		=	payingAmt	-	amt;
				if(remain >0){
					document.getElementById("amt2").value	=	parseFloat(remain).toFixed(2);
				}else{
					document.getElementById("amt2").value	=	0.00;
				}
				//alert(value);*/
				
			}
			
			function paymentModeSelectInitial(){
		//alert("paymentModeSelectInitial");
		//alert('payment mode:'+document.getElementById("paymentMode2").value);
		if(document.getElementById("paymentMode2").value=='1001'){
			//alert("venky33");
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
			document.getElementById("remarks2").style.display="none";
		}else if(document.getElementById("paymentMode2").value=='1002' || document.getElementById("paymentMode2").value=='1003'){
			//alert("venky22");
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="table";
			document.getElementById("cardNumber2").style.display="table";
			document.getElementById("bank2").style.display="table";
			document.getElementById("cardType2").style.display="table";
			document.getElementById("batchNumber2").style.display="table";
			document.getElementById("approvalNo2").style.display="table";
			document.getElementById("tid2").style.display="table";
			document.getElementById("chequeDate2").style.display="table";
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
			document.getElementById("chequeNeftRno2").style.display="table";
			document.getElementById("remarks2").style.display="table";
		}else if(document.getElementById("paymentMode2").value=='1006' ){
			//alert("Venky11");
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="table";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNumber2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="table";
			document.getElementById("chequeDate2").style.display="table";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}else{
			//alert("venky12");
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
			
		function paymentModeSelect(value,iteration){
			if(document.getElementById("paymentMode"+iteration).value=='1001'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNumber2"+iteration).style.display="none";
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
				document.getElementById("batchNumber2"+iteration).style.display="table";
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
				document.getElementById("batchNumber2"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="table";
				document.getElementById("remarks"+iteration).style.display="table";
				document.getElementById("rowDel"+iteration).style.display="table";
			}else{
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNumber2"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="none";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="none";
				document.getElementById("rowDel"+iteration).style.display="table";
			}
		}
			
			//added function for Ajax call
			function getPaymentType(value){
			//alert("-----------value----------"+ value);
				var patientId = document.getElementById("patientId").value;
				var episodeId = document.getElementById("episodeId").value;
			    if(value=='cash'){
					//alert("------cash-----value----------"+ value);
					document.getElementById("pName").value 	='CASH';
					document.getElementById("payer1").value	='CASH'; 
				}else{ 
					//creditType
					$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getPatientPayerType&patientId="+patientId+"&episodeId="+episodeId,
						dataType:"json",
						success: function(data){
							if(data.length){
								$.each(data, function(i,data){
										//alert("----------data2-----"+data.payerName);
										document.getElementById("pName").value  = data.payerName; 
										document.getElementById("payer1").value = data.payerName; 
								});
								//
							if(document.getElementById("pName").value=='CASH'){
								jQuery.blockUI({ 
									theme:     true, 
									title:    'OP Pharmacy', 
									message:  'You Are A Cash Patient. You Cannot Change Into Credit Mode ', 
									timeout:   2000
								});
								document.getElementById("cashType").checked=true;
								document.getElementById("creditType").checked=false;
							}
							}
						}
						
					});
					//add code here recAmt  netAmt
					document.getElementById("recAmt").value = document.getElementById("netAmt").value;
			    }
			}
			
			function checkBalance(){
				var flag1;
				//alert("===========flag1======="+document.getElementById('authenticateABC').value);
				//var flag		=	saveValidate();
				var validatonFlag = $("#saveForm").validationEngine('validate');
				var flag;
				if(validatonFlag){
					flag1=true;
					flag		=	saveValidate();
				}else{
					flag = "0";
					return false;
				}
				if(flag=="1"){
					var payingAmt	=	parseFloat(document.getElementById("netAmt").value);
					var tbl 		= 	document.getElementById('multiPaymentTbl');
					var lastRow 	= 	tbl.rows.length;
					var recieveAmt	=	parseFloat(document.getElementById("recAmt").value);
					var totalAmt	=	0.0;
					var discAmt 	=  parseFloat(document.getElementById("discAmt").value);
					var vat		= parseFloat(document.getElementById("vat").value);
					var netAmtwithoutvat = parseFloat(document.getElementById("totAmount").value);
					var totNetAmt   = netAmtwithoutvat + vat;
					//alert("totNetAmt"+totNetAmt+"--discAmt--"+discAmt);
					if( totNetAmt == discAmt && (document.getElementById('authenticatedBy').value=="null" || document.getElementById('authenticatedBy').value=="") ){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Pharmacy stock issue', 
							message:  'Please Enter Authenticate Credentials', 
							timeout:   2000 
						});
						return false;
					}
					for(var i=2;i<lastRow;i++){
						if(document.getElementById("amt"+i).value != ""){
							totalAmt	=	totalAmt+parseFloat(document.getElementById("amt"+i).value);
						}
					}
			
				
					//alert(totalAmt+""+payingAmt)
					if(payingAmt != totalAmt && (document.getElementById('authenticatedBy').value=="null" || document.getElementById('authenticatedBy').value=="") ){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Pharmacy stock issue', 
							message:  'Please Enter Authenticate Credentials', 
							timeout:   2000 
						});
						return false;
					}
					else{
						if(document.getElementById("outamt").value>0){
							//alert("hie");
							flag1= false;
							//alert("hie"+flag1);
						}
						if(!flag1){
							//alert(document.getElementById('authenticatedBy').value);

							if((document.getElementById('authenticatedBy').value=="null" || document.getElementById('authenticatedBy').value=="") && parseFloat(payingAmt) > parseFloat(recieveAmt)){
								jQuery.blockUI({ 
									theme:     true, 
									title:    'Pharmacy stock issue', 
									message:  'Recieving Amount Not Matched', 
									timeout:   2000 
								});
								console.log("3---");
								return false;
							}else{
										if(document.getElementById('authenticatedBy').value=="null" || document.getElementById('authenticatedBy').value==""){
										jQuery.blockUI({ 
										theme:     true, 
										title:    'Authenticate', 
										message:  'Please Enter Authenticate Credentials', 
										timeout:   2000 
									});
									return false;
								}
							}
							if(document.getElementById("discAmt").value!="" && document.getElementById("discAmt").value!="0"&& document.getElementById("discAuthorisedBy").value==""){
									$('#discAuthorisedBy').addClass("validate[required,maxSize[4000]]");
									//console.log("4---");
									return false;
							}
							//set('savePharmacyStockIssueForOPD');
							//console.log("5---");
							return true;
							
						}else{
							if(document.getElementById("discAmt").value!="" && document.getElementById("discAmt").value!="0"&& document.getElementById("discAuthorisedBy").value==""){
								$('#discAuthorisedBy').addClass("validate[required,maxSize[4000]]");
								return false;
							}else{//set('savePharmacyStockIssueForOPD');
								console.log("6---");
								return true;
							}
							
						}
					}
				}else{
					jQuery.blockUI({
					
						theme:     true, 
						title:    'Pharmacy stock issue', 
						message:  'Please Select a Drug To Issue', 
						timeout:   2000 
					});
					console.log("7---");
					return false;
				}
				
			}
			
			var Example1 = new (function() {
				var $stopwatch, // Stopwatch element on the page
				incrementTime = 70, // Timer speed in milliseconds
				currentTime = 0, // Current time in hundredths of a second
				updateTimer = function() {
					$stopwatch.html(formatTime(currentTime));
					currentTime += incrementTime / 10;
				},
				init = function() {
					$stopwatch = $('#stopwatch');
					Example1.Timer = jQuery.timer(updateTimer, incrementTime, true);
				};
				this.resetStopwatch = function() {
					currentTime = 0;
					this.Timer.stop().once();
				};
				$(init);
			});
			
			function pad(number, length) {
				var str = '' + number;
				while (str.length < length) {str = '0' + str;}
				return str;
			}
			function formatTime(time) {
				var min = parseInt(time / 6000),
					sec = parseInt(time / 100) - (min * 60),
					hundredths = pad(time - (sec * 100) - (min * 6000), 2);
				return (min > 0 ? pad(min, 2) : "00") + ":" + pad(sec, 2) + ":" + hundredths;
			}
			var windp=""; 
			function printFilePHR(id){
				windp = window.open("Prints/"+id+".pdf","Report","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
				windp.window.focus();
				 windp = window.open("Prints/Pharmacy"+id+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				 windp.window.focus();
			}
			
			function closeWin(){
				if(windp && windp.open() && !windp.closed)windp.close();
			}
				
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Pharmacy Stock Issue </h3>    
				</div>
				<div id="blockedId" style="background: rgb(96, 146, 195) none repeat scroll 0% 0%; color: rgb(255, 255, 255); font-weight: 700; font-size: small;"></div>
				<form id="saveForm" name="saveForm" action="pharmacyStockIssueAction.do" method="post">
					<table width="100%" border="0">
						<tr >
							<td  width="25%" align="right" >Start Time </td>
							<td  width="35%" ><%=currentDate%><input type="hidden" id="time" name="time" value="<%=currentDate%>" readOnly /> </td>
							<!-- <td  width="20%" align="right" style="display:none;" >Timer :  </td>
							<td  width="20%" style="display:none;"><span id="stopwatch">00:00:00</span> </td> -->
							<td align="right" width="25%">Payer Type:<span class="mandatory">*</span></td>
							<td width="50%" >
								<input type="radio" name="paymentType" id="creditType" value="credit" onclick="getPaymentType(this.value)"/>Credit &nbsp;
								<input type="radio" name="paymentType" id="cashType" checked value="cash" onclick="getPaymentType(this.value)"/>Cash
							</td>
						</tr>
						<tr>
							<td align="right" width="25%">Customer Type </td>
							<td width="35%">
								<select name="customerType" id="customerType" class="input_field_dropdown" onchange="displayCustomerTypeValues(this.value)">
									<option  value="opd">OPD</option>
								</select>
							</td>
							<td align="right">Store Point</td>
							<td><input type="text" id="deductedStore" name="deductedStore" class="input_field_medium" readOnly /></td>
							<!-- <td width="20%">&nbsp;</td>
							<td width="20%">&nbsp;</td>  -->
							<!--for payer type -->
							<!--<td align="right" width="25%">Payer Type:<span class="mandatory">*</span></td>
							<td width="50%" >
								<input type="radio" name="paymentType" id="creditType" value="credit" onclick="getPaymentType(this.value)"/>Credit &nbsp;
								<input type="radio" name="paymentType" id="cashType" checked value="cash" onclick="getPaymentType(this.value)"/>Cash
							</td> -->
						</tr>
						<tr id="opd1">
							<td align="right">Patient Id <span class="mandatory">*</span></td>
							<td>
								<input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" readOnly />
							</td>
							<td align="right">Patient Name </td>
							<td>
								<input type="text" id="patientName" name="patientName" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr id="opd2">
							<td align="right">Age</td>
							<td>
								<input  type="text" id="age" name="age" class="input_field_medium" readOnly />
							</td>
							<td align="right">Episode Id </td>
							<td>
								<input type="text" id="episodeId" name="episodeId" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr id="opd3">
							<td align="right">Prescribed By <span class="mandatory">*</span></td>
							<td><input type="text" id="prescribedBy" name="prescribedBy" class="input_field_medium validate[required]" readOnly /></td>
							<!--  added column for Payer type -->
							<td align="right">Payer Name:</td>
							<td width="35%"><input type="text" id="payer1" name="payer1" class="input_field_medium" readOnly /></td>
							
						</tr>
						<tr id="opd3">
							<td align="right">Patient Category</td>
							<td><input type="text" id="patientCategory" name="patientCategory" class="input_field_medium" readOnly /></td>
							<td align="right" style="display:none">Billing Type</td>
							<td width="35%" style="display:none"><input type="text" id="billingType" name="billingType" class="input_field_medium" readOnly /></td>
							
						</tr>
						<tr>
							<td colspan="4">
								<table width="50%">
									<tr class="tblFooters">
										<td class="tblFooters" align="left"></td>&nbsp;&nbsp;
										<td align="right"class="highRiskColor">&nbsp;&nbsp;</td>
										<td align="left">High Risk Drugs</td>
										<td  class="laslColor">&nbsp;</td>
										<td align="left">LASA Drug</td>
										<td  class="antiBioColor">&nbsp;</td>
										<td align="left">Restricted Antibiotics</td>
									</tr>
								</table>
							</td>
						</tr>
						
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Drug Details</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="4">
								<div style="width:100%; height:200px; overflow:scroll; border:1px solid;">
									<table border="0" id="pharmacyTbl" name="pharmacyTbl" width="100%">
										<tr class="hder">
											<td width="2%">Check</td>
											<td width="2%">S.No.</td>
											<td width="10%">Drugs Name<span class="mandatory">*</span></td>
											<td width="12%" id="genericName">Generic Name</td>
											<td width="2%">Scheduled</td>
											<td width="5%">Batch No.</td>
											<td width="5%">Expiry</td>
											<td width="5%">MRP</td>
											<td width="5%">Location</td>
											<td style="display:none" width="2%" >VAT(%)</td>
											<td width="2%">Stock</td>
											<td width="2%">Ordered Qty</td>
											<td width="2%" id="issueQty" style="display:none">Issued Qty</td>
											<td width="3%" id="drugCfrmQty">Cnf Qty<span class="mandatory">*</span></td>
											<td width="2%" id="balQty">Balance Qty</td>
											<td width="5%">Amount</td>
											<td width="2%" id="discountPer">Discount(%)</td>
											<td width="2%" id="discAmnt">Disc Amt</td>
											<td width="10%" id="reasonForChange">Reason for change<span class="mandatory">*</span></td>
											<td width="10%" id="drugInstruction">Drug Instruction</td>
											<td width="30%" id="dosageDetails">Dosage Details</td>
											<!--<td width="5%" id="generatedDate">Date</td>-->
											<td width="5%" id="modifyRow" >Substitute</td>
											<!--<td width="5%" id="resetRow">Reset</td>-->
										</tr>
									</table>
									<input type="hidden" name="pharmacyTblLength" id="pharmacyTblLength" value=""/>
								</div>
							</td>
						</tr>
						<tr>
							<td colspan="4">
								<table id="paymentTbl" name="paymentTbl" border="0" width="100%" style="display:none;">
									<tr align="center">
										<td colspan="4" align="left"><fieldset class="step"><legend>Payment Details</legend></fieldset></td>
									</tr>
									<tr>
										<td align="right">Total Amount</td>
										<td>&#x20b9; &nbsp;<input type="text" id="totAmount" name="totAmount" class="input_field_medium validate[custom[amount]]" value="0" readonly > </td>
										<td colspan="2">&nbsp;</td>
									</tr>
									<tr id="opdDiscount">
										<td align="right">Discount: Amount</td>
										<td>&#x20b9; &nbsp;<input type="text" id="discAmt" name="discAmt" class="input_field_medium validate[custom[amount]]" onchange="GetOPDPercentage()" > <input type="text" id="disc" name="disc" size="5" class="input_field_medium " onchange="GetOfferAmount()">% </td>
										<td colspan="2">&nbsp;</td>
									</tr>
									<tr>
										<td align="right">Reason for Discount</td>
										<td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<textarea id="discAuthorisedBy" name="discAuthorisedBy"></textarea></td>
										<td colspan="2">&nbsp;</td>
									</tr>
									<tr style="display:none">
										<td align="right">VAT Amount</td>
										<td>&#x20b9; &nbsp;<input type="text" id="vat" name="vat" class="input_field_medium validate[custom[amount]]" size="5" value="0" ></td>
										<td colspan="2">&nbsp;</td>
									</tr>
									<tr>
										<td align="right">Net Amount</td>
										<td>&#x20b9; &nbsp;<input type="text" id="netAmt" name="netAmt" readOnly class="input_field_medium validate[custom[amount],maxSize[15]]"  ></td>
										<td colspan="2">&nbsp;</td>
									</tr>
									<tr>
										<td align="right">Received Amount<span class="mandatory">*</span></td>
										<td>&#x20b9; &nbsp;<input type="text" id="recAmt" name="recAmt" class="input_field_medium validate[required,custom[amount],maxSize[15]]" onblur="calcBalance();"></td>
										<td colspan="2">&nbsp;</td>
									</tr>
									<tr>
										<td align="right">Balance</td>
										<td>&#x20b9; &nbsp;<input type="text" id="bal" name="bal" class="input_field_medium " readonly></td>
										<td colspan="2">&nbsp;</td>
									</tr>
									
									<tr>
										<td align="right">Outstanding Amount</td>
										<td>&#x20b9; &nbsp;<input type="text" id="outamt" name="outamt" class="input_field_medium " readonly></td>
										<td colspan="2">&nbsp;</td>
									</tr>
									
									<tr>
										<td colspan="6">
											<table width="100%" border="0" id="multiPaymentTbl">
												<tr align="center">
													<td colspan="11" align="left"><fieldset class="step"><legend></legend></fieldset></td>
												</tr>
												<tr class="hder">
													<td width="12%">Payment Mode<span class="mandatory">*</span></td>
													<td width="5%">Amount<span class="mandatory">*</span></td>
													<td width="12%">Card Holder Name<span class="mandatory">*</span></span></td>
													<td width="12%">Card Number<span class="mandatory">*</span></td>
													<td width="12%">Bank<span class="mandatory">*</span></td>
													<td width="12%">Card Type</td>
													<td width="8%">Batch Number</td>
													<td width="7%">Invoice No.</td>
												<td width="7%" class="invoice">TID</td>
												<td width="6%" >Date<span class="mandatory">*</span></td>
												<td width="7%">Cheque/NEFT R.No.<span class="mandatory">*</span></td>
												<td width="6%"class="amd">Remarks</td>
												<td width="5%">Delete</td>
												</tr>
												<tr>
													<td align="center">
														<select name="paymentMode2" id="paymentMode2" onChange="paymentModeSelectInitial();changeMandotory(this.value);" class="input_field_mdropdown validate[required]">
															<option  value="" >Select</option>
																<% try{
																 Hashtable ht			=	util.getPaymentModeList() ;
																 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
																 Integer id				=	0;
																 String desc			=	"";
																 for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();
																	if(desc.equalsIgnoreCase("cash")){%>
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
															$("#paymentMode2 option[value=1006]").hide();
															$("#paymentMode2 option[value=1007]").hide();
														</script>
													</td>
													<td align="center"><input type="text" maxlength="10" name="amt2" id="amt2" style="direction:RTL;" class="input_field_small validate[required,custom[amount]]" value="" onChange="checkAmountBalance(this.value);" style="display:table"/></td>
													<td align="center"><input type="text" maxlength="10" name="holderName2" id="holderName2"  class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]" style="display:none"/></td>
													<td align="center"><input type="text" name="cardNumber2" id="cardNumber2"  maxlength="20" class="input_field_medium validate[required, custom[onlyNumbers,minSize[16]]]" style="display:none"/></td>
													<td align="center"><select id="bank2" name="bank2" class="input_field_medium validate[required]" style="display:none">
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
													<td align="center"><select id="cardType2" name="cardType2"  style="display:none">
														<option value="" >Select</option>
														<option value="VISA" >VISA CARD</option>
														<option value="VISAELECTRON" >VISA ELECTRON</option>
														<option value="MASTERCARD" >MASTER CARD</option>
														<option value="MAESTRO" >MAESTRO</option>
														<option value="CIRRUS">CIRRUS</option>
														<option value="AMERICANEXPRESS">AMERICAN EXPRESS</option>
													</select>
												</td>
													<td align="center"><input type="text" name="batchNumber2" id="batchNumber2"  style="display:none"/></td>
													<td align="center"><input type="text" name="approvalNo2" id="approvalNo2" class="input_field_medium validate[optional, custom[onlyNumbers,minSize[1]]]" style="display:none"/></td>
												<td align="center"><input type="text" name="tid2" id="tid2" class="input_field_medium validate[optional, custom[onlyNumbers,minSize[3]]]" style="display:none"/></td>
												<td align="center"><input type="text" name="chequeDate2" id="chequeDate2" placeholder="DD/MM/YYYY" size="7"  readOnly> </td>										
												<td align="center"><input type="text" name="chequeNeftRno2" id="chequeNeftRno2"  type="String" style="display:none"/></td>
												<td align="center"><input type="text" name="remarks2" id="remarks2"  style="display:none"/></td>
												
												<td align="center"></td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="PaymentModeAddButtonId" style="display:table;">
										<td colspan="4" align="right">
											<input type="button" id="btnAdd" value="Add Row" onClick="addPaymentModeRows()">
											<input type="hidden" id="multiPaymentTblLength" name="multiPaymentTblLength" value="2">
										</td>
									</tr>
								</table>
							</td>
						</tr>
						<tr>
							<th align="right" colspan="2">											
<!-- 								<input type="submit" id="bill" name="bill" value="Bill" onclick="return validations('printReceipt');" /> -->
                                  	<input type="button" name="authenticateABC" id="authenticateABC" value="Authenticate"/>
									<!-- Abdm Check box start here -->
								<input type="checkbox" name="adbmM2Invoice" id="adbmM2Invoice" ><lable  id="linkAbha" style="font-weight: normal;">Link with ABHA</lable>
								<!-- Abdm Check box end here -->
							    <input type="button" id="save" name="save" value="Save" class="addPointerEvents" onclick="if(checkBalance()){console.log('checkblance true');paymentlinkLab('savePharmacyStockIssueForOPD');document.getElementById('save').disabled=true}else{console.log('checkblance false');document.getElementById('save').disabled=false;return false;}" " />
						<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								<input type="hidden" id="drugsId" name="drugsId"/>
								<input type="hidden" id="molecule" name="molecule"/>
								<input type="hidden" id="route" name="route"/>
								<input type="hidden" id="strength" name="strength"/>
								<input type="hidden" id="stock" name="stock"/>
								<input type="hidden" id="orderId" name="orderId"/>	
								<input type="hidden" id="episodeId" name="episodeId"/> 
								<input type="hidden" id="printPatientId" name="printPatientId" value='<%=request.getAttribute("printPatientId")%>'/> 
								<input type="hidden" id="receiptId" name="receiptId"/> 
								<input type="hidden" id="patientStatus" name="patientStatus"/> 
								<input type="hidden" id="remarks" name="remarks"/> 
								<input type="hidden" id="doctorId" name="doctorId" value='<%=request.getAttribute("doctorId")%>'   /> 
								<input type="hidden" id="pName" name="pName" value=""/>
								
								<input type="hidden" id="FullYear" name="FullYear" />
								<input type="hidden" id="abhaNumber" name="abhaNumber" />
								<input type="hidden" id="abhaAddress" name="abhaAddress" />
								<input type="hidden" id="phoneNo" name="phoneNo" />
								<input type="hidden" id="gender" name="gender" />
								
								<input type="hidden" id="authenticatedBy" name="authenticatedBy" value=""/>
		<%		if(request.getAttribute("formBeanDetails")!=null){
					ArrayList<DrugsVo>  mtrlist	=	(ArrayList<DrugsVo>) request.getAttribute("formBeanDetails");
					if(mtrlist!=null && mtrlist.size()>0){%>
					<input type="hidden" id="length" name="length" value="<%=mtrlist.size()%>"/>
				<%}
		}%>
							</th>
						</tr>
					</table>
				</form>
				
				 <div id="authenticateABC-content"></div>
			</div>
		</div>
	</body>