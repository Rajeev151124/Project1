<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="com.cgsl.neura.finance.PaymentDAO"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="com.cgsl.neura.bean.PaymentDetailsTbl" %>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.MaterialGroupAmountVO" %>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%Utility util = Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" scope="page" />
<style>
.amount1{
padding-right:70px;
}
</style>
	<script>
		$(document).ready(function(){ 
			<% if(request.getAttribute("authorizeId") != null && request.getAttribute("logoStatus")!=null && request.getAttribute("logoStatus").equals("")) {
				String id = request.getAttribute("authorizeId").toString(); 
			%>
				printFile1('<%= id %>');
			<% } %>	
		<%	if(request.getAttribute("printFormId") != null && !request.getAttribute("printFormId").equals("")) {
			String printName	=	(String)request.getAttribute("printFormId");%>
			printFile('<%=printName%>');
			<% }if(request.getAttribute("printDoctorPrescription") != null) {
				String id = request.getAttribute("printDoctorPrescription").toString(); 
			%>
				printDoctorPrescriptionFile('<%= id %>');
			<% } %>	
			$("#saveForm").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
		});
		
		function printFile1(recId) {
			var filePath = "Prints/AuthorizePaymentBillReprint" + recId + ".pdf";
			
			var wind1 = window.open(filePath, "Report1", "toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind1.window.focus();
		}
		function printDoctorPrescriptionFile(recId) {
			var filePath = "Prints/Payment" + recId + ".pdf";
			window.open(filePath, "Report1", "toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			window.focus();
		}

            var wind=""; 
			function printFile(printName){
				wind = window.open("Prints/"+printName+".pdf","Report","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
				wind.window.focus();
			}
		function rePrint() {
			var recId = document.getElementById("receiptId").value;
			var wind1 = window.open("Prints/Payment" + recId + ".pdf", "Report", "toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");		
			wind1.window.focus();
		}

		function set(target) {
			if (target == "outStandingBillReprintWithoutLogo") {
				document.saveForm.logoStatus.value = "withoutLogo";
				target = "outStandingBillReprint";
			} else if (target == "outStandingBillReprint") {
				document.saveForm.logoStatus.value = "";
			}
			document.saveForm.dispatch.value = target;
		}
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchPatientWiseOutStandingReceipts",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},		
				select: function( event, ui ) {
					$(" #patientId ").val( ui.item.id );
					$(" #episodeId ").val( ui.item.episodeId );
					$(" #receiptId ").val( ui.item.receiptId);
					$(" #authenId ").val( ui.item.authenId);
					$(" #billNo ").val( ui.item.billNo);
					
					document.getElementById("patientId").readOnly=true;
					if(ui.item.episodeId.startsWith("OP")) {			 
					  $('#doctorPrescription').show();
					}
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("patientId").value='';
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
				.append( "<a>" + item.id + "-" + item.name + "-" + item.episodeId + "-" + item.billNo + "</a>" )
				.appendTo( ul );
				
			};	
			
		});
	</script>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Outstanding Bill Reprint</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="outstandingBillRePrintAction.do" method="post">
					<table width="60%" align="left" border="0">
						<tr>
							<td width="50%" align="right">Patient Id<span class="mandatory">*</span></td>
							<td width="20%" align="left"><input type="text" class="input_field_medium validate[required,custom[onlyLetterNumber]]" id="patientId" maxlength="14" size="20" name="patientId" value="" /></td>	
							<td width="10%" align="left"><input name="print" type="submit"  value="Print" id="Print" onclick="set('outStandingBillReprint');" /></td>
						    <td width="10%" align="left"><input name="reprintforwithoutLogo" type="submit" value="Without Logo Print" id="reprintforwithoutLogo" onclick="set('outStandingBillReprintWithoutLogo');" /></td>
							<td width="10%" align="left" id="doctorPrescription"><input type="submit" name="doctorPrescription" value="Print Doctor Prescription" onclick="set('rePrintDoctorPrescription1');"/></td>
							<input type="hidden" id="dispatch" name="dispatch">
							<input type="hidden" id="episodeId" name="episodeId">
							<input type="hidden" id="patientId" name="patientId">
							<input type="hidden" id="receiptId" name="receiptId">
							<input type="hidden" id="printCount" name="printCount">
							<input type="hidden" id="invoiceNo" name="invoiceNo">
							<input type="hidden" id="billNo" name="billNo">
							<input type="hidden" name="logoStatus" id="logoStatus" />
							<input type="hidden" name="authenId" id="authenId" />
						</tr>
					</table>
				</form>				
			</div>
		</div>
	</body>
