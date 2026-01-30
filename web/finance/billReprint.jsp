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
			<%		String msg = "";
			if (request.getAttribute("totalamt") != null) {
				msg = request.getAttribute("totalamt").toString();%>
				jQuery.blockUI({ 
					theme:     true, 
					title:    'TotalAmt', 
					message:  '<%=msg%>', 
					timeout:   4000 
				});
	<%		}%>
			<%if(request.getAttribute("receiptId")!=null && request.getAttribute("logoStatus")!=null && request.getAttribute("logoStatus").equals("")){
				String printN	=	(String)request.getAttribute("pathId");
				String id	=	(String)request.getAttribute("receiptId");%>
				<%if(printN!=null){%>
					document.getElementById("receiptId").value='<%=id%>';
					document.getElementById("rePrint").style.display="table-cell";
					//document.getElementById("duplicatePrint").style.display="table-cell";
					printFile12('<%=printN%>');
				<%}else{%>
					document.getElementById("receiptId").value='<%=id%>';
					document.getElementById("rePrint").style.display="table-cell";
					//document.getElementById("duplicatePrint").style.display="table-cell";
					printFile1('<%=id%>');
				<%}	%>
				
	<%		}  %>	
	<%if(request.getAttribute("printWithoutIP")!=null && !request.getAttribute("printWithoutIP").equals("")){
		String printName1	=	(String)request.getAttribute("printFormId");%>
		printFile('<%=printName1%>');
	<%}%>
	<%	if(request.getAttribute("printFormId") != null && !request.getAttribute("printFormId").equals("")) {
		String printName	=	(String)request.getAttribute("printFormId");%>
		printFile('<%=printName%>');
		<%}%>
		<%	if(request.getAttribute("printWithoutIP") != null && !request.getAttribute("printWithoutIP").equals("")) {
		String printName1	=	(String)request.getAttribute("printWithoutIP");%>
		printFilee('<%=printName1%>');
		<%}%>
	<%if(request.getAttribute("printDoctorPrescription")!=null){
				
				String id = request.getAttribute("printDoctorPrescription").toString(); %>
				
				printDoctorPrescriptionFile('<%=id%>');
	<%		}  %>
	<%if(request.getAttribute("printDoctorPrescriptionUpdated")!=null){
		
		String id = request.getAttribute("printDoctorPrescriptionUpdated").toString(); %>
		
		printDoctorPrescriptionFile1('<%=id%>');
<%		}  %>
			$("#saveForm").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
		});
		function printFile12(recId){
				var wind1="";
				//wind1 = window.open("Prints/Payment"+recId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				//wind1 = window.open("Prints/PaymentWaterMark"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1 = window.open("Prints/"+recId+".pdf","Report","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");				
				wind1.window.focus();
		}
		function printFile1(recId){
				var wind1="";
				//wind1 = window.open("Prints/Payment"+recId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1 = window.open("Prints/PaymentWaterMark"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				//wind1 = window.open("Prints/"+recId+".pdf","Report","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");				
				wind1.window.focus();
		}
	 function printDoctorPrescriptionFile(recId){
				var wind2;
				wind2 =  window.open("Prints/PaymentDP"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind2.window.focus();
		}
		function printDoctorPrescriptionFile1(recId){
			var wind2;
			wind2 =  window.open("Prints/"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind2.window.focus();
		}
		 var wind=""; 
			function printFile(printName){
				wind = window.open("Prints/"+printName+".pdf","Report","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
				wind.window.focus();
			}
			var windd=""; 
			function printFilee(printName1){
				windd = window.open("Prints/"+printName1+".pdf","Report","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
				windd.window.focus();
			}
		
		function rePrint(){
			
			<%String printNameForWithoutLogo	=	(String)request.getAttribute("pathIdForWithOutLogo");
			String id	=	(String)request.getAttribute("receiptId");%>
			var printNameWithoutLogo = "";
			<%if(printNameForWithoutLogo!=null){%>
				document.getElementById("receiptId").value='<%=id%>';
				printNameWithoutLogo = '<%=printNameForWithoutLogo%>';
			<%}%>
			var recId	= document.getElementById("receiptId").value;
			var wind3="";
			if(printNameWithoutLogo!=null && printNameWithoutLogo!=""){
				wind3 = window.open("Prints/"+printNameWithoutLogo+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");		
				wind3.window.focus();
			}else{
				wind3 = window.open("Prints/Payment"+recId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");		
				wind3.window.focus();
			}
		}
		function duplicateReprint(){
			var recId	= document.getElementById("receiptId").value;
			var wind4="";
			wind4 = window.open("Prints/PaymentWaterMark"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind4.window.focus();
		}
		function resetServiceValue(){
			document.getElementById("patientId").value='';
			document.getElementById("episodeId").value='';
			document.getElementById("receiptId").value='';
			document.getElementById("episodeType").value='';
			document.getElementById("printCount").value='';
			document.getElementById("invoiceNo").value='';
			document.getElementById("patientId").readOnly=false;
			document.getElementById("rePrint").style.display="none";
		}
		function set(target){
			if(target=="billReprintWithoutLogo"){
				document.saveForm.logoStatus.value="withoutLogo";
				target="billReprint";
			}else if(target=="billReprint"){
				document.saveForm.logoStatus.value="";
			}
			else if(target=="opdBackDateBillReprint"){
				document.saveForm.logoStatus.value="";
			}
			document.saveForm.dispatch.value=target;
		}
			
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchPatientWiseReceipts",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},		
				select: function( event, ui ) {
					$(" #patientId ").val( ui.item.id );
					$(" #episodeId ").val( ui.item.episode );
					$(" #receiptId ").val( ui.item.receiptId);
					$(" #episodeType ").val( ui.item.episodeType);
					$(" #printCount ").val( ui.item.printCount);
					$(" #invoiceNo ").val( ui.item.invoiceNo);
					$(" #billno ").val( ui.item.billno);
					document.getElementById("patientId").readOnly=true;
					if(ui.item.episode.startsWith("OP")) {			 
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
				.append( "<a>" + item.id + "-" + item.name + "-" + item.episode+ "-" + item.receiptId+"-" + item.billDate+ "</a>" )
				.appendTo( ul );
				
			};	
			
		});
		
		
		
	</script>
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Bill Reprint</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="billReprintAction.do" method="post">
					<table width="60%" align="left" border="0">
						<tr>
							<td width="50%" align="right">Patient ID<span class="mandatory">*</span></td>
							<td width="20%" align="left"><input type="text" 	class="input_field_medium validate[required,custom[onlyLetterNumber]]" id="patientId" maxlength="14" size="20" name="patientId" value="" /></td>	
							<td width="10%" align="left"><input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/></td>
							<td width="10%" align="left"><input name="print" type="submit" 	value="Print" id="Print" onclick="set('billReprint');" /></td>
							<td width="10%" align="left" style="display:none;"><input name="print1" type="submit" 	value="Back Date Print" id="Print1" onclick="set('opdBackDateBillReprint');" /></td>
							<td width="10%" align="left"><input name="totalbillAmt" type="submit" 	value="Total Print" id="totalbillAmt" onclick="set('billReprint');" /></td>
						    <td width="10%" align="left"><input type="submit" id="rePrintWithoutLogo" name="rePrintWithoutLogo" value="Without Logo Print" onclick="set('billReprintWithoutLogo');"/></td>
							<td width="10%" align="left" id="doctorPrescription" style="display:none;"><input type="submit" name="doctorPrescription"  value="Print Doctor Prescription" onclick="set('rePrintDoctorPrescription');"/></td>
			
							<td width="10%" align="left" id="rePrint" style="display:none;"><input name="Reprint" type="button" value="Remove Duplicate Mark" id="Reprint" onclick="rePrint();"/></td>
							
							<td width="10%" align="left" id="duplicatePrint" style="display:none;"><input name="duPrint" type="button" value="Duplicate Mark" id="duPrint" onclick="duplicateReprint();"/></td>
							<input type="hidden" id="dispatch" name="dispatch">
							<input type="hidden" id="episodeId" name="episodeId">
							<input type="hidden" id="receiptId" name="receiptId">
							<input type="hidden" id="episodeType" name="episodeType">
							<input type="hidden" id="printCount" name="printCount">
							<input type="hidden" id="invoiceNo" name="invoiceNo">
							<input type="hidden" id="billno" name="billno">
							<input type="hidden" name="logoStatus" id="logoStatus" />
						</tr>
					</table>
				</form>				
			</div>
		</div>
	</body>	
