<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.PharmacyStockIssueItemTbl"%>
<%@ page import="com.cgsl.neura.bean.DrugsVo"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance(); %>
<%	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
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
		<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/wrapr.js"></script>
<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/helper.js"></script>
<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/system.js"></script>	
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>		
		<script>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000);
								
				//alert(target);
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
			
			$(function() {
				$('#dateOfBirth').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#cardValidityDate').datepicker({ 
				 	minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#chequeValidityDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
			});
			
			// Patient OPD SFS
			function GetValueFromChild(id,firstName,episodeId,epiosdeType,EpsiodeDate,Status) {
				document.getElementById("patientId").value		=	id;
				document.getElementById("patientName").value	=	firstName;
				document.getElementById("episodeId").value		=	episodeId;
				document.getElementById("fetch").click();
			}			
			// Drug SFS
			function getDrugValuesFromDrugSFS(drugId,drugName,molecule,route,storageLocation,strength,stock) {
				document.getElementById("drugs").value 			= 	drugId;
			}
			
			function withoutLogo() {
				<% if(request.getAttribute("pdfId2") != null){
						String id = request.getAttribute("pdfId2").toString(); %>
						print('<%=id%>');// it is stock issue ID
		            <%		}	%>
			}
						
			//for updating the rows for OPD			
			function addRowToUpdateTable(lineItem,updateOrReset){
				var drugsID=document.getElementById("drugsId").value;
				//alert(drugsID);
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getSpPharmacyStock&id="+drugsID,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,small){
								$.each(small, function(property, cheif) {
									//console.log("property----"+property);
									if(property=="drugsArray"){
										if(cheif.length){
											$.each(cheif, function(s,data){
											//console.log("property----"+property);
												updatePharmacyRowsFromAjax(data, lineItem, updateOrReset);
											});	
										}
									}
								});	
							});
						}
					}
				});
			}
			//calling ajax update function 
			function updatePharmacyRowsFromAjax(data, iteration, updateOrReset){
				var tbl 		= 	document.getElementById('pharmacyTbl');
				var lastRow 	= 	tbl.rows.length;
				var drugsName	=	document.getElementById("drugs").value;
				var tblRows=document.getElementById('pharmacyTbl').rows
				var tblCols=tblRows[iteration].cells;
								
				if(updateOrReset == 'R'){
					document.getElementById('drugName'+iteration).value =  changedDrugNameTemp;
					document.getElementById("drugCfrmQty"+iteration).value='';
					document.getElementById("balQty"+iteration).value='';
					document.getElementById("drugAmount"+iteration).value='';
				}
				var tbl 		= 	document.getElementById('pharmacyTbl');
				tbl.style.width	=	'150%';
				var lastRow 	= 	tbl.rows.length;
				for(var l=1;l<lastRow;l++){
					var totla	=	0;
					if(document.getElementById('pharmacyCheck'+l).checked) {
						var d	=	document.getElementById('drugAmount'+l).value
						totla	=	parseInt(totla)	+	parseInt(d);
					}
				}
				
				document.getElementById('batchNoText'+iteration).innerHTML=data.batchNo;
				document.getElementById('expDateText'+iteration).innerHTML=data.expDate;
				document.getElementById('mrpText'+iteration).innerHTML=data.mrp;
				document.getElementById('vatText'+iteration).innerHTML='5.00';
				document.getElementById('drugStockText'+iteration).innerHTML=data.stock;
				document.getElementById('batchNo'+iteration).value=data.batchNo;
				document.getElementById('expDate'+iteration).value=data.expDate;
				document.getElementById('mrp'+iteration).value=data.mrp;
				document.getElementById('vat'+iteration).value='5.00';
				document.getElementById('drugStock'+iteration).value=data.stock;
				
				var orderQtyTxt	=	document.getElementById('drugQtyText'+iteration).value;
				var issueQtyTxt	=	document.getElementById('issueQtyText'+iteration).value;
				if(!isNaN(orderQtyTxt) && orderQtyTxt!=null && orderQtyTxt!="" && !isNaN(issueQtyTxt) && issueQtyTxt!=null && issueQtyTxt!=""){
					var confrmQty	=	parseInt(orderQtyTxt) - parseInt(issueQtyTxt);
					document.getElementById('drugCfrmQty'+iteration).value	=	confrmQty;
					document.getElementById('balQty'+iteration).value	=	'0';
					var tot = parseInt(document.getElementById('mrp'+iteration).value) * parseInt(document.getElementById('drugCfrmQty'+iteration).value);
					document.getElementById('drugAmount'+iteration).value	=	parseInt(tot);
				}	
				
				
				var col	=	document.getElementById('pharmacyTbl').rows[0].cells.length;
				document.saveForm.pharmacyTblLength.value				=	iteration;
				resetDrugValue();
			}
			//end for updating rows
			
			
			function calcBalance() {
				var recAmt 		= 	document.getElementById('recAmt').value;
				var netamt 		= 	document.getElementById('netAmt').value;
				if(recAmt != null && recAmt != "" && netamt != null && netamt != "") {
					var bal 	= 	parseFloat(netamt)-parseFloat(recAmt);
					document.getElementById('bal').value				=	bal.toFixed(2);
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

				set(target);
			}
			
			function resetValidation(){
				$('#saveForm')[0].submit();
			}
			
			function loadValues() {
			<%
 				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			%>
			
			<%	if(request.getAttribute("formBean") != null) {
					form 				=	(PharmacyStockIssueItemTbl) request.getAttribute("formBean"); 
					if(form.getPharStockIssueHeaderTbl().getCustomerType() == "opd") {		%>
						document.getElementById("patientId").value		=	'<%=form.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId()%>';
						document.getElementById("patientName").value	=	'<%=form.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getFirstName()%>';
						document.getElementById("episodeId").value		=	'<%=form.getPharStockIssueHeaderTbl().getEpisodeDetailsTbl().getEpisodeId()%>';

			<%			if(form.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob() != null) { %>
							document.getElementById("age").value		=	'<%=util.convertDatetoAge(sdfDB.format(form.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getDob()))%>';
			<%			}	%>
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
				document.getElementById('vatText'+iteration).innerHTML=val7;
				document.getElementById('vat'+iteration).value=val7;
				document.getElementById('drugStockText'+iteration).innerHTML=val5;
				document.getElementById('drugStock'+iteration).value=val5;
				var orderQtyTxt	=	document.getElementById('drugQtyText'+iteration).value;;
				document.getElementById('drugCfrmQty'+iteration).value=orderQtyTxt;
				//document.getElementById('drugCfrmQty'+iteration).value="0";
				document.getElementById('balQty'+iteration).value=document.getElementById('drugQty'+iteration).value-orderQtyTxt;
				document.getElementById('drugAmount'+iteration).value="0";
				document.getElementById('modifyDrug'+iteration).disabled=true;
				//document.getElementById('resetDrug'+iteration).disabled=true;
				calculateOPDLineAmount(iteration);
				deleteRowsForMaterialAddingFromPopup(document.getElementById('changedDrugId'+iteration).value,iteration);
			}
			
			function addPharmacyRowsFromPopup(val1,val2,val3,val4,val5,val6,val7,val8,val9,iteration){
				addPharmacyRowsFromOPD('');
				
				var len	=	document.saveForm.pharmacyTblLength.value
				document.getElementById('locationId'+len).value=val8;
				document.getElementById('storeId'+len).value=val9;
				document.getElementById("serviceRenderId"+len).value	=	document.getElementById("serviceRenderId"+iteration).value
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
						document.getElementById('serviceRenderId' + i).id		=	'serviceRenderId' + j;
						document.getElementById('serviceRenderId' + j).name		=	'serviceRenderId' + j;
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
						//document.getElementById('discountPer' + i).id			=	'discountPer' + j;
						//document.getElementById('discountPer' + j).name			=	'discountPer' + j;
						//document.getElementById('discountPer'+j).onchange 		= 	function(){calculateDiscAmount(j)};
						//document.getElementById('discAmnt' + i).id				=	'discAmnt' + j;
						//document.getElementById('discAmnt' + j).name			=	'discAmnt' + j;
						document.getElementById('reasonForChange' + i).id		=	'reasonForChange' + j;
						document.getElementById('reasonForChange' + j).name		=	'reasonForChange' + j;
						document.getElementById('drugInstruction' + i).id		=	'drugInstruction' + j;
						document.getElementById('drugInstruction' + j).name		=	'drugInstruction' + j;
						document.getElementById('dosageDetails' + i).id			=	'dosageDetails' + j;
						document.getElementById('dosageDetails' + j).name		=	'dosageDetails' + j;
						document.getElementById('modifyDrug' + i).id			=	'modifyDrug' + j;
						document.getElementById('modifyDrug' + j).name			=	'modifyDrug' + j;
						document.getElementById('modifyDrug'+j).onclick 		= 	function(){ PopupCenter('changeDrugsMaterialIP.jsp?iteration='+j,'111',835,650,'search')};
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
			
			<%	if(request.getAttribute("formBeanDetails")!=null){%>
					document.getElementById("patientId").value = '<%= request.getParameter("patientId")%>';
					document.getElementById("patientName").value = '<%= request.getParameter("patientName")%>';
					document.getElementById("episodeId").value = '<%= request.getParameter("episodeId")%>';
					document.getElementById("prescribedBy").value = '<%= request.getParameter("prescribedBy")%>';
					document.getElementById("patientCategory").value = '<%= request.getParameter("patientCategory")%>';
					document.getElementById("billingType").value = '<%= request.getParameter("billingType")%>';
					document.getElementById("age").value = '<%= request.getParameter("age")%>';
					document.getElementById("orderId").value = '<%= request.getParameter("orderID")%>';
					var cgTot=0;
					var sgTot=0;
					var igTot=0;
					var gstTot=0;
				//alert('<%= request.getParameter("patientId")%>');
				<%
				String patID =request.getParameter("patientId");
				 System.out.println("testing the values..........."+patID);
				String abhaNumber="";
				String abhaAddress="";
				String phoneNo ="";
				String gender="";
				 String DOB = util.patientDob(patID);
				 PatientDetailsTbl patdetails= (PatientDetailsTbl)util.getObject("PatientDetailsTbl","patientId" , patID, 0, 0l);
				if(patdetails!=null) {
					
				abhaNumber = patdetails.getAbhaNumber();
				abhaAddress =patdetails.getAbhaAddress();
				phoneNo = patdetails.getMobile();
				gender= patdetails.getMasterGenderTbl().getGenderDesc();}
				%>
					document.getElementById("abhaNumber").value='<%=abhaNumber%>';
					document.getElementById("abhaAddress").value='<%=abhaAddress%>';
					document.getElementById("phoneNo").value='<%=phoneNo%>';
					document.getElementById("gender").value='<%=gender%>';
					document.getElementById("FullYear").value='<%=DOB%>';
					
					
			<%		ArrayList<DrugsVo>  mtrlist	=	(ArrayList<DrugsVo>) request.getAttribute("formBeanDetails");
					if(mtrlist!=null && mtrlist.size()>0){
						Iterator mit = mtrlist.iterator();
						int k = 1;
						while(mit.hasNext()){
							double mrp=0.0;
							double cg=0;
							double sg=0;
							double ig=0;
							DrugsVo childBean	=	(DrugsVo)mit.next(); %>
						<%	if(childBean!=null){%>
								addPharmacyRowsFromOPD('<%=childBean.getRowColor()%>');
							<%	if(childBean.getMaterialNo()!=null){  %>
									document.getElementById("drugsId<%=k%>").value	 				 =	'<%=childBean.getMaterialNo()%>';
							<%	}if(childBean.getServiceRenderId()!=null){  %>
									document.getElementById("serviceRenderId<%=k%>").value			 =	'<%=childBean.getServiceRenderId()%>';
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
							<%		mrp = Double.parseDouble(childBean.getPrice());
								}if(childBean.getQuantity()!=null){  %>
									//document.getElementById("modifyDrug<%=k%>").disabled			 =	true;
									//document.getElementById("resetDrug<%=k%>").disabled				 =	true;
									document.getElementById("drugStockText<%=k%>").innerHTML		 =	parseInt('<%=childBean.getQuantity()%>');
									document.getElementById("drugStock<%=k%>").value				 =	parseInt('<%=childBean.getQuantity()%>');
							<%	}if(childBean.getQuantityOrdered()!=null){  %>
									document.getElementById("drugQtyText<%=k%>").value				 =	'<%=childBean.getQuantityOrdered()%>';
									document.getElementById("drugQty<%=k%>").value					 =	'<%=childBean.getQuantityOrdered()%>';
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
									//while(note.indexOf('<br>') != -1) {
									while(note.indexOf('<br/>') != -1 || note.indexOf('<br') != -1) {	
										note = note.replace('<br/>', '\n');
									}
									document.getElementById("drugInstruction<%=k%>").value			 =	note;
							<%	}if(childBean.getDosageDetails()!=null){  %>
									document.getElementById("dosageDetails<%=k%>").value			 =	'<%=childBean.getDosageDetails()%>';
							<%	}if(childBean.getPlant()!=null){  %>
									document.getElementById("locationId<%=k%>").value				 =	'<%=childBean.getPlant()%>';
							<%	}if(childBean.getStoreId()!=null){  %>
									document.getElementById("storeId<%=k%>").value					 =	'<%=childBean.getStoreId()%>';
							<%	}if(childBean.getDate()!=null){  %>
									//document.getElementById("generatedDate<%=k%>").value			 =	'<%=childBean.getDate()%>';
							<%	}if(childBean.getVatPer()!=null){  %>
									document.getElementById('vatText<%=k%>').innerHTML 				 =	'<%=childBean.getVatPer()%>';
									document.getElementById('vat<%=k%>').value	 					 =	'<%=childBean.getVatPer()%>';
							<%	}%>
								
							<%	}
								if(childBean.getCgstId()!=null){	%>
									document.getElementById('cgId<%=k%>').value	=		'<%=childBean.getCgstId()%>';
							<%	}
								if(childBean.getSgstId()!=null){	%>
									document.getElementById('sgId<%=k%>').value	=		'<%=childBean.getSgstId()%>';
							<%	}
								if(childBean.getIgstId()!=null){	%>
									document.getElementById('igId<%=k%>').value	=		'<%=childBean.getIgstId()%>';
							<%	}
								if(childBean.getCgstPer()!=null){	%>
									document.getElementById('cgPer<%=k%>').value	=		'<%=childBean.getCgstPer()%>';
							<%		cg =Double.parseDouble(childBean.getCgstPer().toString());
								}
								if(childBean.getSgstPer()!=null){	%>
									document.getElementById('sgPer<%=k%>').value	=		'<%=childBean.getSgstPer()%>';
							<%		sg =Double.parseDouble(childBean.getSgstPer().toString());
								}
								if(childBean.getIgstPer()!=null){	%>
									document.getElementById('igPer<%=k%>').value	=		'<%=childBean.getIgstPer()%>';
							<%		ig =Double.parseDouble(childBean.getIgstPer().toString());
								}
								double gst= 100;
								double unitPriceWithoutGst= 0.0;
								gst= gst+cg+sg+ig;
								unitPriceWithoutGst= (mrp*100/gst);
								%>
								var rateWithoutGst = <%=unitPriceWithoutGst%>;
								document.getElementById('unitPriceWithoutGst<%=k%>').value	=		rateWithoutGst.toFixed(2); 
								var orderQtyTxt	=	document.getElementById('drugQtyText<%=k%>').value;
								var issueQtyTxt	=	document.getElementById('issueQtyText<%=k%>').value;
								if(!isNaN(orderQtyTxt) && orderQtyTxt!=null && orderQtyTxt!="" && !isNaN(issueQtyTxt) && issueQtyTxt!=null && issueQtyTxt!=""){
									var confrmQty	=	parseInt(orderQtyTxt) - parseInt(issueQtyTxt);
									document.getElementById('drugCfrmQty<%=k%>').value	=	'0';
									document.getElementById('balQty<%=k%>').value	=	confrmQty;
									var tot = parseInt(document.getElementById('mrp<%=k%>').value) * parseInt(document.getElementById('drugCfrmQty<%=k%>').value);
									document.getElementById('drugAmount<%=k%>').value	=	parseInt(0);
								}										
							<% 	if(childBean.getConfirmQty()!=null){	%>
									document.getElementById('drugCfrmQty<%=k%>').value	=		'<%=childBean.getConfirmQty()%>';
									calculateOPDLineAmount('<%=k%>');
							<%	}
								k++;
								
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
				if(color!="" && color!="Green"){
					row.setAttribute('bgColor',color);
				}
				var cell0 		= 	row.insertCell(0);
				var el0 		= 	document.createElement('input');
				el0.type 		= 	'Checkbox';
				el0.name 		= 	'pharmacyCheck' + iteration;
				el0.id 			= 	'pharmacyCheck' + iteration;
				el0.onclick		=	function(){checkQuantity(iteration) };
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
				
				/* var eSl0 		= 	document.createElement('input');
				eSl0.type 		= 	'hidden';
				eSl0.name 		= 	'StoreID' + iteration;
				eSl0.id 		= 	'StoreID' + iteration;
				eSl0.value 			= 	'1004';
				cell0.appendChild(eSl0);*/
				cell0.appendChild(el102); 
				
				var el103 		= 	document.createElement('Input') ;
				el103.type		=	'hidden';
				el103.name 		= 	'movementType' + iteration;
				el103.id 		= 	'movementType' + iteration;
				cell0.appendChild(el103);
				
				var el104 		= 	document.createElement('Input') ;
				el104.type		=	'hidden';
				el104.name 		= 	'serviceRenderId' + iteration;
				el104.id 		= 	'serviceRenderId' + iteration;
				cell0.appendChild(el104);
				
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
				//el23.appendChild(textNode);
				cell3.appendChild(el23);
				var el3 		= 	document.createElement('input');
				el3.type 		= 	'hidden';
				el3.name 		= 	'genericName' + iteration;
				el3.id 			= 	'genericName' + iteration;
				cell3.appendChild(el3);	
				
				
				var cell4 		=	row.insertCell(4);
				cell4.style		=	'display:none';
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
				
				var cell8 		=	row.insertCell(8);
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
				cell13.appendChild(el13);
				var d0		= 	document.createElement('input');
				d0.type 		= 	'hidden';
				d0.name 		= 	'drugAmtWithoutGst' + iteration;
				d0.id 		= 	'drugAmtWithoutGst' + iteration;
				d0.setAttribute('class','input_field_text');
				cell13.appendChild(d0);					
				var d1		= 	document.createElement('input');
				d1.type 		= 	'hidden';
				d1.name 		= 	'rowGst' + iteration;
				d1.id 		= 	'rowGst' + iteration;
				d1.setAttribute('class','input_field_text');
				cell13.appendChild(d1);	
				
				var cell14 		= 	row.insertCell(15);
				var el14 		= 	document.createElement('textarea'); 
				el14.type		=	'textarea';
				el14.name		=	'reasonForChange'+iteration;
				el14.id			=	'reasonForChange'+iteration;
				el14.style.width=	'100%';
				el14.rows		=	"2";
				el14.cols		=	"50";
				el14.setAttribute('class','input_field_medium validate[maxSize[999]]');
				cell14.appendChild(el14);
				
				var cell15 		= 	row.insertCell(16);
				var el15 		= 	document.createElement('textarea'); 
				el15.type		=	'textarea';
				el15.name		=	'drugInstruction'+iteration;
				el15.id			=	'drugInstruction'+iteration;
				el15.style.width=	'100%';
				el15.rows		=	"2";
				el15.cols		=	"50";
				el15.setAttribute("readOnly","true");
				cell15.appendChild(el15);
				
				
				var cell16 		= 	row.insertCell(17);
				var el16 		= 	document.createElement('textarea'); 
				el16.type		=	'textarea';
				el16.name		=	'dosageDetails'+iteration;
				el16.id			=	'dosageDetails'+iteration;
				el16.style.width=	'100%';
				el16.rows		=	"2";
				el16.cols		=	"50";
				el16.setAttribute("readOnly","true");
				cell16.appendChild(el16);
				
			/*	var cell17 		= 	row.insertCell(18);
				var el17 		= 	document.createElement('input'); 
				el17.type		=	'text';
				el17.name		=	'generatedDate'+iteration;
				el17.id			=	'generatedDate'+iteration;
				el17.setAttribute("readOnly","true");
				cell17.appendChild(el17);*/
				
				var cell18 		= row.insertCell(18);
				var el18 		= document.createElement('input');
				el18.type		= "button";
				el18.name 		= 'modifyDrug'+ iteration;
				el18.id 		= 'modifyDrug'+ iteration;
				el18.value 		=  'M';
				el18.onclick	=  function(){ PopupCenter('changeDrugsMaterialIP.jsp?iteration='+iteration,'111',835,650,'search')};
				cell18.appendChild(el18);
				
				//rate without gst
				var cellrg		=	row.insertCell(19);
				var elrg    	= 	document.createElement('input');
				elrg.type 		= 	'hidden';
				elrg.name 		= 	'unitPriceWithoutGst' + iteration;
				elrg.id 		= 	'unitPriceWithoutGst' + iteration;
				//elrg.style.width=	'100%';
				elrg.setAttribute("readOnly","true");
				//elrg.setAttribute('class','input_field_text validate[custom[amount]]');
				cellrg.appendChild(elrg);
				var cellcg		=	row.insertCell(20);
				var elcg    	= 	document.createElement('input');
				elcg.type 		= 	'hidden';
				elcg.name 		= 	'cgPer' + iteration;
				elcg.id 		= 	'cgPer' + iteration;
				//elcg.style.width=	'100%';
				elcg.setAttribute("readOnly","true");
				//elcg.setAttribute('class','input_field_text validate[custom[amount]]');
				cellcg.appendChild(elcg);
				var elcgid		= 	document.createElement('input');
				elcgid.type 		= 	'hidden';
				elcgid.name 		= 	'cgId' + iteration;
				elcgid.id 		= 	'cgId' + iteration;
				cellcg.appendChild(elcgid);	
				var cellcg1		=	row.insertCell(21);
				var elcg1    	= 	document.createElement('input');
				elcg1.type 		= 	'hidden';
				elcg1.name 		= 	'cgAmt' + iteration;
				elcg1.id 		= 	'cgAmt' + iteration;
				//elcg1.style.width=	'100%';
				elcg1.setAttribute("readOnly","true");
				//elcg1.setAttribute('class','input_field_text validate[custom[amount]]');
				cellcg1.appendChild(elcg1);
				
				
				var cellsg		=	row.insertCell(22);
				var elsg    	= 	document.createElement('input');
				elsg.type 		= 	'hidden';
				elsg.name 		= 	'sgPer' + iteration;
				elsg.id 		= 	'sgPer' + iteration;
				//elsg.style.width=	'100%';
				elsg.setAttribute("readOnly","true");
				//elsg.setAttribute('class','input_field_text validate[custom[amount]]');
				cellsg.appendChild(elsg);
				var elsgid		= 	document.createElement('input');
				elsgid.type 		= 	'hidden';
				elsgid.name 		= 	'sgId' + iteration;
				elsgid.id 		= 	'sgId' + iteration;
				cellsg.appendChild(elsgid);
				var cellsg1		=	row.insertCell(23);
				var elsg1    	= 	document.createElement('input');
				elsg1.type 		= 	'hidden';
				elsg1.name 		= 	'sgAmt' + iteration;
				elsg1.id 		= 	'sgAmt' + iteration;
				//elsg1.style.width=	'100%';
				elsg1.setAttribute("readOnly","true");
				//elsg1.setAttribute('class','input_field_text validate[custom[amount]]');
				cellsg1.appendChild(elsg1);
				
				var cellig		=	row.insertCell(24);
				var elig    	= 	document.createElement('input');
				elig.type 		= 	'hidden';
				elig.name 		= 	'igPer' + iteration;
				elig.id 		= 	'igPer' + iteration;
				//elig.style.width=	'100%';
				elig.setAttribute("readOnly","true");
				//elig.setAttribute('class','input_field_text validate[custom[amount]]');
				cellig.appendChild(elig);
				var eligid		= 	document.createElement('input');
				eligid.type 		= 	'hidden';
				eligid.name 		= 	'igId' + iteration;
				cellig.id 		= 	'igId' + iteration;
				cellsg.appendChild(eligid);
				var cellig1		=	row.insertCell(25);
				var elig1    	= 	document.createElement('input');
				elig1.type 		= 	'hidden';
				elig1.name 		= 	'igAmt' + iteration;
				elig1.id 		= 	'igAmt' + iteration;
				//elig1.style.width=	'100%';
				elig1.setAttribute("readOnly","true");
				//elig1.setAttribute('class','input_field_text validate[custom[amount]]');
				cellig1.appendChild(elig1);
				
				/*var cell19		= row.insertCell(20);
				var el19 		= document.createElement('input');
				el19.type		= "button";
				el19.name		= 'resetDrug'+ iteration;
				el19.id 		= 'resetDrug'+ iteration;
				el19.value 		=  'R';
				//el19.onclick	=  function(){ resetChangedDrugName(changedDrugIdTemp,iteration);};
				cell19.appendChild(el19);*/
				
				document.saveForm.pharmacyTblLength.value				=	iteration;
				$('#saveForm').validationEngine('hide');	
			}
			
			
			function checkQuantity(iteration){
				var val		=	document.getElementById("drugCfrmQty"+iteration).value;
				if(val!="" && parseInt(val)>0 && !isNaN(val)){
					
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Pharmacy Stock Issue', 
						message:  'Please Enter Quantity', 
						timeout:   2000 
					});
					document.getElementById("pharmacyCheck"+iteration).checked	=	false;
				}
			}
			
			function calculateOPDLineAmount(iteration) {//on change of drug amount
				$('#paymentModeId').removeClass('validate[required]');
				$('#recAmt').removeClass('validate[required,custom[amount],maxSize[15]]');
				
				if(document.getElementById("mrp"+iteration).value=="" || document.getElementById("drugCfrmQty"+iteration).value==""){
					document.getElementById('drugAmount'+iteration).value	=	"";
					document.getElementById('drugCfrmQty'+iteration).value	=	"0";
					updateBalanceQuantity(iteration);
					document.getElementById("pharmacyCheck"+iteration).checked	=	false;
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
						document.getElementById("pharmacyCheck"+iteration).checked	=	false;
						updateBalanceQuantity(iteration);
						document.getElementById("pharmacyCheck"+iteration).checked	=	false;
						return false;
					}else{
						var mrp		=	document.getElementById("mrp"+iteration).value;
						var quant	=	document.getElementById("drugCfrmQty"+iteration).value;
						var mrpWithoutGst		=	parseFloat(document.getElementById("unitPriceWithoutGst"+iteration).value);
						var gstTotal=0;
						if(parseInt(quant)<=parseInt(document.getElementById('drugStock'+iteration).value)){
							var exceedFlag	=	checkOtherBatchesQuant(iteration);
							if(exceedFlag=="0" && (parseInt(quant)<=parseInt(document.getElementById('drugQty'+iteration).value))){
								var amount	=	parseFloat(mrp) * parseInt(quant);
								document.getElementById('drugAmount'+iteration).value	=	parseFloat(amount).toFixed(2);
								var amount1		=	document.getElementById('drugAmount'+iteration).value;
								if(document.getElementById('vat'+iteration).value!=""){
									var vatPer		=	document.getElementById('vat'+iteration).value;
									var vatAmt		=	(parseFloat(amount1) * parseFloat(vatPer))/100;
									document.getElementById('vatAmt'+iteration).value	=	parseFloat(vatAmt).toFixed(2);
								}
								var drugAmtWithoutGst	=	parseFloat(mrpWithoutGst) * quant;
								document.getElementById('drugAmtWithoutGst'+iteration).value	=	parseFloat(drugAmtWithoutGst).toFixed(2);
								var drugAmtWithoutGst1		=	document.getElementById('drugAmtWithoutGst'+iteration).value;
								var cgPer,sgPer,igPer;
								var cgAmt=0;
								var sgAmt=0;
								var igAmt=0;
								var rowGst=0;
								if(document.getElementById('cgPer'+iteration).value!=""){
									 cgPer		=	document.getElementById('cgPer'+iteration).value;
									 cgAmt		=	(parseFloat(drugAmtWithoutGst1) * parseFloat(cgPer))/100;
									document.getElementById('cgAmt'+iteration).value	=	parseFloat(cgAmt).toFixed(2);
								}
								if(document.getElementById('sgPer'+iteration).value!=""){
									 sgPer		=	document.getElementById('sgPer'+iteration).value;
									 sgAmt		=	(parseFloat(drugAmtWithoutGst1) * parseFloat(sgPer))/100;
									document.getElementById('sgAmt'+iteration).value	=	parseFloat(sgAmt).toFixed(2);
								}
								if(document.getElementById('igPer'+iteration).value!=""){
									 igPer		=	document.getElementById('igPer'+iteration).value;
									 igAmt		=	(parseFloat(drugAmtWithoutGst1) * parseFloat(igPer))/100;
									document.getElementById('igAmt'+iteration).value	=	parseFloat(igAmt).toFixed(2);
								}
								 rowGst=parseFloat(cgAmt)+parseFloat(sgAmt)+parseFloat(igAmt);//line item total gst
								document.getElementById('rowGst'+iteration).value=parseFloat(rowGst).toFixed(2);
								//alert("row");
								var tbllen 		= 	document.saveForm.pharmacyTblLength.value;
								//alert("----"+tbllen);
								updateBalanceQuantity(iteration);
								document.getElementById("pharmacyCheck"+iteration).checked	=	true;
								for (i=1;i<=tbllen;i++){
									//alert("gstTotal--"+gstTotal+"--rowgst----"+document.getElementById('rowGst'+i).value);
										if(document.getElementById("pharmacyCheck"+i).checked){
										//alert("gstTotal--"+gstTotal+"--rowgst----"+document.getElementById('rowGst'+i).value);
										gstTotal=parseFloat(gstTotal)+parseFloat(document.getElementById('rowGst'+i).value);//total gst for all line items
										document.getElementById('gstTot').value=parseFloat(gstTotal).toFixed(2);	
										}
								}
								checkQuantity(iteration);
							}else{
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Pharmacy Stock Issue', 
									message:  'Quantity should not exceed ordered quantity ', 
									timeout:   2000 
								});
								document.getElementById('drugCfrmQty'+iteration).value	=	"";
								document.getElementById('drugAmount'+iteration).value	=	"";
								document.getElementById("pharmacyCheck"+iteration).checked	=	false;
								updateBalanceQuantity(iteration);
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
							document.getElementById("pharmacyCheck"+iteration).checked	=	false;
							updateBalanceQuantity(iteration);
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
			
	   $(document).ready(function () {
		   var popups = [];
				$('#saveForm').validationEngine();
				// Prevent form submission when "Enter" key is pressed
				$('#saveForm').on('keydown', function(e) {
					if (e.key === 'Enter') { 
						if ($('#save').is(':focus')) {
								e.preventDefault(); 
								set('savePharmacyStockIssueForIPD'); 
							} else {
								e.preventDefault();
							}
					}
				});
			<%	if(request.getAttribute("pdfId")!=null){
					String id = request.getAttribute("pdfId").toString(); %>
					//printLabel('<%=id%>');
					//printFile1('<%=id%>');
			<%	}  %>
			
			<%	if(request.getAttribute("formBeanDetails")!=null){%>
					$("#customerType option[value='opd']").attr("selected","selected");
					displayCustomerTypeValues("opd");
					opdDrugs();
			<%	}%>
		
			<%	if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   
					if(!status.equalsIgnoreCase("Drugs Saved Successfully")){	%>
							jQuery.blockUI( { 
							theme:     true, 
							title:    'Pharmacy Stock Issue', 
							message:  '<%=status%>',
							timeout:   2000 
						});
			<%			}
			  }
			//added by varshini
				if(request.getAttribute("pdfId1") != null){
					String id = request.getAttribute("pdfId1").toString(); %>
					printBillIpd('<%=id%>');// it is stock issue ID
            <%	}	%>

				var wind=""; 
			<%if(request.getAttribute("itemList")!=null){
				  ArrayList<PharmacyStockIssueItemTbl>	itemList	=	(ArrayList<PharmacyStockIssueItemTbl>)request.getAttribute("itemList");
				  Iterator itr	=	itemList.iterator();	
				  while(itr.hasNext()){
					  PharmacyStockIssueItemTbl issueItem		=	(PharmacyStockIssueItemTbl)itr.next();
				      String patientId  = "";
				      String patientName= "";
				      String  drugName  = "";
				      String  batchNo   = "";
				      String  expiryDate = "";
				      String  formOfDosage="";
				      int  stock     =0 ;
				      if(issueItem.getPharStockIssueHeaderTbl()!=null){
				    	  patientId = issueItem.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getPatientId();	  
				      }if(issueItem.getPharStockIssueHeaderTbl()!=null){
				    	  patientName = issueItem.getPharStockIssueHeaderTbl().getPatientDetailsTbl().getFirstName();	  
				      }if(issueItem.getMsMatServiceHeaderSpTbl()!=null){
				    	  drugName = issueItem.getMsMatServiceHeaderSpTbl().getMaterialDesc();	  
				      }if(issueItem.getBatchNo()!=null){
				    	  batchNo = issueItem.getBatchNo();	  
				      }if(issueItem.getExpDate()!=null){
				    	  expiryDate = issueItem.getExpDate().toString();	  
				      }if(issueItem.getReqQuantity()!=null){
				    	  stock = issueItem.getConfirmQuantity();	  
				      }if(issueItem.getMsMatServiceHeaderSpTbl().getMsFormOfDosageSpTbl()!=null){
						  formOfDosage = issueItem.getMsMatServiceHeaderSpTbl().getMsFormOfDosageSpTbl().getFormOfDosageSpId();
				      }if(formOfDosage!=null && formOfDosage.equalsIgnoreCase("TAB")){
				      %>
				     //var url		= 'pharmacyStockIssueDrugWisePrint.jsp?patientId='+'<%=patientId%>'+'&patientName='+'<%=patientName%>'+'&drugName='+'<%=drugName%>'+'&batchNo='+'<%=batchNo%>'+'&expiryDate='+'<%=expiryDate%>'+'&stock='+'<%=stock%>';
				     //popups.push(window.open(url,'','width=200, height=100'));
			 <%}
			 }
			}	      
          %>    
		  
		  if(document.getElementById("abhaAddress").value =='' || document.getElementById("abhaAddress").value ==null || document.getElementById("abhaNumber").value ==''|| document.getElementById("abhaNumber").value =='null' ){
						document.getElementById('adbmM2Invoice').style.display="none";
						document.getElementById('linkAbha').style.display="none";
						
					}else{
						document.getElementById('adbmM2Invoice').style.display="inline-block";
						document.getElementById('linkAbha').style.display="inline-block";
					}
		 });
			function printFile1(recId){
				var wind1 = "";
				wind1 = window.open("Prints/Pharmacy"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1.window.focus();
			}
			
			function printLabel(stockId){
				var queryString 	= 	"";	 
				var pid				= 	document.getElementById("printPatientId").value;	 
				queryString 		= 	queryString +"stockIssueId="+stockId+"&";   
				MM_openBrWindow('pharmacyStickerPrint.jsp?'+queryString,'','width=750,height=900');	
			}
			
			function displayCustomerTypeValues(val) {
				if(val == "opd") {
					document.getElementById("opd1").style.display				=	"table-row";
					document.getElementById("opd2").style.display				=	"table-row";
					document.getElementById("opd3").style.display				=	"table-row";
					deletePharmacyRows();
				}
				resetCustomerValues();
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
			
			function resetCustomerValues() {
				document.getElementById("patientId").value				=	"";
				document.getElementById("patientName").value			=	"";
				document.getElementById("age").value					=	"";
				document.getElementById("prescribedBy").value			=	"";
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
				if(flag=="1"){
					//set('savePharmacyStockIssueForIPD');
					return true;
					
				}else{
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Pharmacy stock issue', 
						message:  'Please Select a Drug To Issue', 
						timeout:   2000 
					});
					return false;
				}
				
			}
			
			function printBill(printPatientId){
				 wind = window.open("Prints/rptPharmacyStockIssuePayment"+printPatientId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				 wind.window.focus();
			}
			function printBillIpd(printPatientId){
				 wind = window.open("Prints/PharmacyIssueBillsForIpd"+printPatientId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				 wind.window.focus();
			}
			function print(printPatientId){
				 wind = window.open("Prints/PharmacyIssueBills"+printPatientId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				 wind.window.focus();
			}
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			
				
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Pharmacy Stock Issue </h3>    
				</div>
				<form id="saveForm" name="saveForm" action="pharmacyStockIssueAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td align="right" width="25%">Customer Type </td>
							<td width="35%">
								<select name="customerType" id="customerType" class="input_field_dropdown" onchange="displayCustomerTypeValues(this.value)">
									<option  value="ipd">IPD</option>
								</select>
							</td>
							<td width="20%">&nbsp;</td>
							<td width="20%">&nbsp;</td>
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
							<td align="right">Patient Category</td>
							<td><input type="text" id="patientCategory" name="patientCategory" class="input_field_medium" readOnly /></td>
							<td align="right" style="display:none">Billing Type</td>
							<td width="35%" style="display:none"><input type="text" id="billingType" name="billingType" class="input_field_medium" readOnly /></td>
						</tr>
						<tr id="opd3">
							<td align="right">Prescribed By <span class="mandatory">*</span></td>
							<td colspan="3"><input type="text" id="prescribedBy" name="prescribedBy" class="input_field_medium validate[required]" readOnly /></td>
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
											<td width="2%" style="display:none">Scheduled</td>
											<td width="5%">Batch No.</td>
											<td width="5%">Expiry</td>
											<td width="5%">MRP</td>
											<td width="2%" style="display:none" >VAT(%)</td>
											<td width="2%">Stock</td>
											<td width="2%">Ordered Qty</td>
											<td width="2%" id="issueQty" style="display:none">Issued Qty</td>
											<td width="5%" id="drugCfrmQty">Cnf Qty<span class="mandatory">*</span></td>
											<td width="5%" id="balQty">Balance Qty</td>
											<td width="8%">Amount</td>
											<td width="10%" id="reasonForChange">Reason for change<span class="mandatory">*</span></td>
											<td width="10%" id="drugInstruction">Drug Instruction</td>
											<td width="30%" id="dosageDetails">Dosage Details</td>
											<!--<td width="5%" id="generatedDate">Date</td>-->
											<td width="5%" id="modifyRow">Substitute</td>
											<td width="5%" style="display:none" id="mrpWithoutGst">Rate without GST</td>
											<td width="5%" style="display:none" id="cgPer">CGST %</td>
											<td width="5%" style="display:none" id="cgAmt">CGST AMOUNT</td>
											<td width="5%" style="display:none" id="sgPer">SGST %</td>
											<td width="5%" style="display:none" id="sgAmt">SGST AMOUNT</td>
											<td width="5%" style="display:none" id="igPer">IGST %</td>
											<td width="5%" style="display:none" id="igAmt">IGST AMOUNT</td>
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
										<td><input type="text" id="totAmount" name="totAmount" class="input_field_medium validate[custom[amount]]" value="0" readonly > </td>
										<td colspan="2">&nbsp;</td>
									</tr>
									<tr id="opdDiscount">
										<td align="right">Discount: Amount</td>
										<td><input type="text" id="discAmt" name="discAmt" class="input_field_medium validate[custom[amount]]" onchange="GetOPDPercentage()" > <input type="text" id="disc" name="disc" size="5" class="input_field_medium " onchange="GetOfferAmount()">% </td>
										<td colspan="2">&nbsp;</td>
									</tr>
									
									<tr>
										<td align="right">Disc Authorised By</td>
										<td><input type="text" id="discAuthorisedBy" name="discAuthorisedBy" class="input_field_medium validate[custom[onlyLetterSp],maxSize[40]] "></td>
										<td colspan="2">&nbsp;</td>
									</tr>
									<tr>
										<td align="right">VAT Amount</td>
										<td><input type="text" id="vat" name="vat" class="input_field_medium validate[custom[amount]]" size="5" value="0" ></td>
										<td colspan="2">&nbsp;</td>
									</tr>
									<tr>
										<td align="right">Net Amount</td>
										<td><input type="text" id="netAmt" name="netAmt" class="input_field_medium validate[custom[amount],maxSize[15]]"  ></td>
										<td colspan="2">&nbsp;</td>
									</tr>
									<tr>
										<td align="right">Received Amount<span class="mandatory">*</span></td>
										<td><input type="text" id="recAmt" name="recAmt" class="input_field_medium validate[required,custom[amount],maxSize[15]]" onblur="calcBalance();"></td>
										<td colspan="2">&nbsp;</td>
									</tr>
									<tr>
										<td align="right">Balance</td>
										<td><input type="text" id="bal" name="bal" class="input_field_medium " readonly></td>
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
													<td width="12%">Card Holder Name<span class="mandatory">*</span></td>
													<td width="12%">Card Number<span class="mandatory">*</span></td>
													<td width="12%">Bank<span class="mandatory">*</span></td>
													<td width="12%">Card Type<span class="mandatory">*</span></td>
													<td width="8%">Batch Number<span class="mandatory">*</span></td>
												</tr>
												<tr>
													<td align="center">
														<select name="paymentMode2" id="paymentMode2" onChange="paymentModeSelectInitial()" class="input_field_mdropdown validate[required]">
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
																		<%}if(desc.equalsIgnoreCase("credit card") || desc.equalsIgnoreCase("debit card")){%>
																			<option value="<%=id%>" > <%=desc%></option>
																		<%}
																		%>
																			
																  <% }	
																}catch(Exception ex){
																	ex.printStackTrace();
																} %>	
														</select>
													</td>
													<td align="center"><input type="text" maxlength="10" name="amt2" id="amt2" style="direction:RTL;" class="input_field_small validate[required,custom[amount]]" value="" style="display:table"/></td>
													<td align="center"><input type="text" maxlength="10" name="holderName2" id="holderName2" class="input_field_medium validate[required,custom[onlyLetterSp]]" style="display:none"/></td>
													<td align="center"><input type="text" name="cardNumber2" id="cardNumber2" class="input_field_medium validate[required, custom[onlyNumbers,maxSize[16]]]" style="display:none"/></td>
													<td align="center"><select id="bank2" name="bank2" class="input_field_mdropdown validate[required]" style="display:none">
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
													<td align="center"><select id="cardType2" name="cardType2" class="input_field_mdropdown validate[required]" style="display:none">
															<option value="" >Select</option>
															<option value="VISA" >VISA</option>
															<option value="GoldCard" >Gold Card</option>
															<option value="Mastercard" >Master card</option>
														</select>
													</td>
													<td align="center"><input type="text" name="batchNumber2" id="batchNumber2" class="input_field_medium validate[required]" style="display:none"/></td>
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
<!-- 								<input type="submit" id="bill" name="bill" value="Bill" onclick="return validations('printReceipt');" /> --> <!-- onclick="return saveValidate(); -->

								<!-- Abdm Check box start here -->
								<input type="checkbox" name="adbmM2Invoice" id="adbmM2Invoice" ><lable  id="linkAbha" style="font-weight: normal;">Link with ABHA</lable>
								<!-- Abdm Check box end here -->

							    <input type="button" id="save" name="save" value="Save" class="addPointerEvents" 
								onclick="if(saveValidate()){console.log('saveValidate true');paymentlinkLab('savePharmacyStockIssueForIPD');document.getElementById('save').disabled=true}else{console.log('saveValidate false');document.getElementById('save').disabled=false;return false;}" />
							     <input type="button" id="print" name="print" value="Print Without Logo" onclick="withoutLogo()" />
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								<input type="hidden" id="drugsId" name="drugsId"/>
								<input type="hidden" id="molecule" name="molecule"/>
								<input type="hidden" id="route" name="route"/>
								<input type="hidden" id="strength" name="strength"/>
								<input type="hidden" id="stock" name="stock"/>
								<input type="hidden" id="orderId" name="orderId"/>	
								<input type="hidden" id="episodeId" name="episodeId"/> 
								<input type="hidden" id="printPatientId" name="printPatientId"/> 
								<input type="hidden" id="receiptId" name="receiptId"/>
								<input type="hidden" id="gstTot" name="gstTot" value="0.0"/> 
								
								<input type="hidden" id="FullYear" name="FullYear" />
								<input type="hidden" id="abhaNumber" name="abhaNumber" />
								<input type="hidden" id="abhaAddress" name="abhaAddress" />
								<input type="hidden" id="phoneNo" name="phoneNo" />
								<input type="hidden" id="gender" name="gender" />
								
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>