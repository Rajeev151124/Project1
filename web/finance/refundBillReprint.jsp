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
			<%if(request.getAttribute("refundPrint")!=null){
				String refundBillNumber = request.getAttribute("refundPrint").toString(); %>
				opPrintFile('<%=refundBillNumber%>');
	<%		}  %>	
		<%
              if(request.getAttribute("ipReceiptId")!=null){			
				String id = request.getAttribute("ipReceiptId").toString(); %>
				document.getElementById("ipReceiptId").value='<%=id%>';
				document.getElementById("ipReprint").style.display="table-cell";
				ipPrintFile('<%=id%>');
	        <%		}  %>	
			$("#saveForm").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
		});
		
		//for op
		function opPrintFile(recId){
				var wind1="";
				wind1 = window.open("Prints/"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1.window.focus();
		}		
		function opRePrint(){
			var recId	= document.getElementById("refundBillNumber").value;
			var wind1="";
			wind1 = window.open("Prints/"+recId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");		
			wind1.window.focus();
		}
		function opDuplicateReprint(){
			var recId	= document.getElementById("refundBillNumber").value;
			var wind1="";
			wind1 = window.open("Prints/PaymentWaterMark"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind1.window.focus();
		}
		//for ip
		function ipPrintFile(ipRecId){
				var wind1="";
				wind1 = window.open("Prints/"+"PaymentWaterMark"+ipRecId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1.window.focus();
		}
		function ipRePrint(){
			var ipRecId	= document.getElementById("ipReceiptId").value;
			var wind1="";
			wind1 = window.open("Prints/"+"CRNT"+ipRecId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");		
			wind1.window.focus();
		}
		function ipDuplicateReprint(){
			var ipRecId	= document.getElementById("ipReceiptId").value;
			var wind1="";
			wind1 = window.open("Prints/PaymentWaterMark"+ipRecId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind1.window.focus();
		}
		function set(target){
			document.saveForm.dispatch.value=target;
		}
			
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchOPRefundReceipts",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},		
				select: function( event, ui ) {
					$(" #patientId ").val( ui.item.id );
					$(" #episodeId ").val( ui.item.episodeId );
					$(" #refundId ").val( ui.item.refundId);
					$(" #billNo ").val( ui.item.billNo);
					
					document.getElementById("patientId").readOnly=true;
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
				.append( "<a>" + item.id + "-" + item.name + "-" + item.refundId + "-" + item.episodeId + "-" + item.billNo + "</a>" )
				.appendTo( ul );
				
			};	
			
		});
		
		//For IP Patients
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#ipPatientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchIprefundReceipts",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 300
					});					
					},		
				select: function( event, ui ) {
					$(" #ipPatientId ").val( ui.item.id );
					document.getElementById("ipPatientId").readOnly=true;
					$(" #ipReceiptId").val( ui.item.receiptId );
					document.getElementById("ipReceiptId").readOnly=true;
					return false;					
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("ipPatientId").value='';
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
				.append( "<a>" + item.id + "-" + item.name +"-" + item.receiptId +"-"  + item.billDate +  "</a>" )
				.appendTo( ul );
				
			};	
		});
		
		function resetIpPatientValue(){
			document.getElementById("ipPatientId").value =	"";
			document.getElementById("ipPatientId").readOnly = false;
		}
		function resetOpPatientValue(){
			document.getElementById("patientId").value =	"";
			document.getElementById("patientId").readOnly = false;
		}
			
		
	</script>
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Refund Bill Reprint</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="refundBillRePrintAction.do" method="post">
					<table width="60%" align="left" border="0">
						<tr>
							<td width="50%" align="right">OP Patient ID<span class="mandatory">*</span></td>
							<td width="20%" align="left"><input type="text" class="input_field_medium validate[optional,custom[onlyLetterNumber]]" id="patientId" maxlength="14" size="20" name="patientId" value="" /></td>	
							<td width="10%" align="left"><input type="button" id="ipPatClear" name="ipPatClear" value="Clear" onclick="resetOpPatientValue()"/></td>
							<td width="10%" align="left"><input name="print" type="submit" 	value="Print" id="Print" onclick="set('refundBillReprint');" /></td>
							
							<td width="10%" align="left"><input name="opReprint" type="button" value="Remove Duplicate Mark" id="opReprint" onclick="opRePrint();" style="display:none;"/></td>
							<td width="10%" align="left"><input name="opduPrint" type="button" value="Duplicate Mark" id="opduPrint" onclick="opDuplicateReprint();" style="display:none;"/></td>
						    
							<input type="hidden" id="dispatch" name="dispatch">
							<input type="hidden" id="episodeId" name="episodeId">
							<input type="hidden" id="patientId" name="patientId">
							<input type="hidden" id="receiptId" name="receiptId">
							<input type="hidden" id="printCount" name="printCount">
							<input type="hidden" id="invoiceNo" name="invoiceNo">
							<input type="hidden" id="billNo" name="billNo">
							<input type="hidden" name="logoStatus" id="logoStatus" />
							<input type="hidden" name="refundId" id="refundId" />
						</tr>
						<!--  <tr>
							<td width="50%" align="right">IP Patient ID<span class="mandatory">*</span></td>
							<td width="20%" align="left"><input type="text" 	class="input_field_medium validate[optional,custom[onlyLetterNumber]]" id="ipPatientId" maxlength="14" size="20" name="ipPatientId" value="" /></td>	
							<td width="10%" align="left"><input type="button" id="ipPatClear" name="ipPatClear" value="Clear" onclick="resetIpPatientValue()"/></td>
							<td width="10%" align="left"><input name="ipPrint" type="submit" 	value="Print" id="ipPrint" onclick="set('IpRefundReprint');" /></td>
							<td width="10%" align="left"><input name="ipReprint" type="button" value="Remove Duplicate Mark" id="ipReprint" onclick="ipRePrint();" style="display:none;"/></td>
							<td width="10%" align="left"><input name="ipduPrint" type="button" value="Duplicate Mark" id="ipduPrint" onclick="ipDuplicateReprint();" style="display:none;"/></td>
							<input type="hidden" id="ipReceiptId" name="ipReceiptId">
							<input type="hidden" id="ipBillno" name="ipBillno">-->
						</tr>
					</table>
				</form>				
			</div>
		</div>
	</body>	
