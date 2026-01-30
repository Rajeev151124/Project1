<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="com.cgsl.neura.bean.DischargeSummaryNewTbl"%>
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
<%@page import="com.cgsl.neura.bean.EpisodeDocumentsUploadTbl"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.EpisodePayerPlanTbl"%>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@ page import="com.cgsl.neura.bean.EpisodeTagTbl"%>
<%@ page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@ page import ="java.text.DecimalFormat" %>
<%@ page import ="java.text.NumberFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%Utility util = Utility.getInstance();

TokenProcessor tp		=	TokenProcessor.getInstance();
    tp.saveToken(request);
%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" scope="page" />
<style>
.amount1 {
	padding-right: 70px;
}
</style>

<script>
<!-- Clear perpose *** resetServiceValue ***-->
	function resetServiceValue() {
		document.getElementById("patientId").value = '';
		document.getElementById("episodeId").value = '';
		document.getElementById("episodeType").value = '';
		document.getElementById("printCount").value = '';
		document.getElementById("patientId").readOnly = false;
		document.getElementById("rePrint").style.display = "none";
	}
	$(function() {
	  <%   
				if(request.getAttribute("newDisId")!=null){
					String id = request.getAttribute("newDisId").toString(); %>
					printFile('<%=id%>');
		<%		}  %>
			});
		var wind=""; 
		function printFile(newDisId){
			wind = window.open("Prints/DischargeSummary"+newDisId+".pdf","Report","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
			wind.window.focus();
		}
	//print method called
	// function set(target){
			// if(target=="billReprintWithoutLogo"){
				// document.saveForm.logoStatus.value="withoutLogo";
				// target="dischargeSumPrint";
			// }else if(target=="dischargeSumPrint"){
				// document.saveForm.logoStatus.value="";
			// }
			// else if(target=="opdBackDateBillReprint"){
				// document.saveForm.logoStatus.value="";
			// }
			// document.saveForm.dispatch.value=target;
		// }
		function set(target){
			document.saveForm.dispatch.value=target;
		}
	//autocomplete for PatientId,EpisodeID,DischargeDate,PatientNAme
	$(function() {
		var validOptions = [ "/", "[", "]", "!", "@", "#", "$", "%", "^", "&","*", "(", ")", "_", "=", "'", '"', ",", "/", ":", ";", ".", "?" ]
		previousValue = "";
		$("#patientId")
				.autocomplete(
						{
							minLength : 3,
							source : "ajaxAction.do?dispatch=searchDischargeSummaryPatientWiseReceipts",
							open : function(event, ui) {
								$(this).autocomplete("widget").css({
									"width" : 600
								});
							},
							select : function(event, ui) {
								$(" #patientId ").val(ui.item.id);
								$(" #episodeId ").val(ui.item.episode);
								$(" #newDischargeSummaryId ").val(ui.item.newDischargeSummaryId);
								$(" #dischargeSumDate ").val(ui.item.dischargeSumDate);
								$(" #dischargeDesc").val(ui.item.dischargeDesc);
							//	$(" #dischargeType").val(ui.item.dischargeType);
								$(" #dischSummServListId").val(ui.item.dischSummServListId);
								$(" #dischSumNewMedicaId").val(ui.item.dischSumNewMedicaId);
								document.getElementById("patientId").readOnly = true;
								if (ui.item.episode.startsWith("OP")) {
									$('#doctorPrescription').show();
								}
								return false;
							},
							change : function(event, ui) {
								if (ui.item == null) {
									document.getElementById("patientId").value = '';
									return false;
								}
							}
						}).keyup(function() {
					var isValid = false;
					for (i in validOptions) {
						if (validOptions[i] == (this.value.slice(-1))) {
							isValid = true;
						}
					}
					if (isValid) {
						this.value = previousValue

					} else {
						previousValue = this.value;
					}
				}).data("uiAutocomplete")._renderItem = function(ul, item) {
			return $( "<li>" )
			.append( "<a>" + item.id + "-" + item.name + "-" + item.episode+ "-" + item.gender+ "-" +item.newDischargeSummaryId + "-" + item.dischargeDesc+"- " +item.dischargeSumDate + "</a>" )
			//.append( "<a>" + item.id + "-" + item.name + "-" + item.episode+ "-" + item.gender+ "-" +item.newDischargeSummaryId +"- " +item.dischargeSumDate + "</a>" )
			.appendTo( ul );
		};

	});
</script>
<body >
		<div id="content">            
			<div id="wrapper"> <!-- ITS WRAPPER USES FOR WHITE SCREN ON FRONTPAGE-->
				<div style="" id="titletxt">
					<h3>DISCHARGE SUMMARY PRINT</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="dischargeSummaryPrintAction.do" method="post">
					<table width="60%" align="left" border="0">
						<tr>
							<td width="50%" align="right">Patient ID<span class="mandatory">*</span></td>
							<td width="20%" align="left"><input type="text" 	class="input_field_medium validate[required,custom[onlyLetterNumber]]" id="patientId" maxlength="14" size="20" name="patientId" value="" /></td>	
							<td width="10%" align="left"><input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/></td>
							<td width="10%" align="left"><input name="print" type="submit" 	value="Print" id="Print" onclick="set('dischargeSumPrint');" /></td>
							<td width="10%" align="left" id="doctorPrescription" style="display:none;"><input type="submit" name="doctorPrescription"  value="Print Doctor Prescription" onclick="set('rePrintDoctorPrescription');"/></td>
							<td width="10%" align="left" id="rePrint" style="display:none;"><input name="Reprint" type="button" value="Remove Duplicate Mark" id="Reprint" onclick="rePrint();"/></td>
							<td width="10%" align="left" id="duplicatePrint" style="display:none;"><input name="duPrint" type="button" value="Duplicate Mark" id="duPrint" onclick="duplicateReprint();"/></td>
							
							<input type="hidden" id="dispatch" name="dispatch">
							<input type="hidden" id="episodeId" name="episodeId">
							<input type="hidden" id="patientId" name="patientId">
							<input type="hidden" id="newDischargeSummaryId" name="newDischargeSummaryId">
							<input type="hidden" id="dischSummServListId" name="dischSummServListId">
							<input type="hidden" id="dischSumNewMedicaId" name="dischSumNewMedicaId">
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							<input type="hidden" id="dischargeDesc" name="dischargeDesc">
						</tr>
					</table>
				</form>				
			</div>
		</div>
	</body>	