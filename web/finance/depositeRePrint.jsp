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
		$(document).ready(function(){ 
			<%if(request.getAttribute("receiptId")!=null){
				
				String id = request.getAttribute("receiptId").toString(); %>
				document.getElementById("receiptId").value='<%=id%>';
				document.getElementById("rePrint").style.display="table-cell";
				printFile1('<%=id%>');
	<%		}  %>	
			$("#saveForm").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
		});
		
		function printFile1(recId){
				var wind1="";
				wind1 = window.open("Prints/PaymentWaterMark"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1.window.focus();
		}
		
		function rePrint(){
			var recId	= document.getElementById("receiptId").value;
			var wind1="";
			wind1 = window.open("Prints/"+recId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");		
			wind1.window.focus();
		}
		function duplicateReprint(){
			var recId	= document.getElementById("receiptId").value;
			var wind1="";
			wind1 = window.open("Prints/"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind1.window.focus();
		}
		function resetServiceValue(){
			document.getElementById("patientId").value='';
			document.getElementById("receiptId").value='';
			document.getElementById("printCount").value='';
			document.getElementById("patientId").readOnly=false;
			document.getElementById("patientId").removeAttribute("readonly");
			document.getElementById("rePrint").style.display="none";
		}
		function set(target){
				document.saveForm.dispatch.value=target;
		}
			
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchDepositPatientWiseReceipts",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 300
					});					
					},		
				select: function( event, ui ) {
					$(" #patientId ").val( ui.item.id );
					document.getElementById("patientId").readOnly=true;
					$(" #receiptId").val( ui.item.receiptId );
					document.getElementById("receiptId").readOnly=true;
					$(" #printCount ").val( ui.item.printCount);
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
					if (this.value.includes(validOptions[i])) {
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
				.append( "<a>" + item.id + "-" + item.name +"-" + item.receiptId +"-" + item.billno +"-" + item.billDate +"-" + item.amount +  "</a>" )
				.appendTo( ul );
				
			};	
		});
		// added by anilkumar for the restrict defalt save preform page
		document.addEventListener("keydown", function(event) {
    if (event.key === "Enter") {
        event.preventDefault(); // Stop form submission or unintended clicks
        return false;
    }
});	
	</script>
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Deposit Bill Reprint</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="depositeRePrintAction.do" method="post">
					<table width="60%" align="left" border="0">
						<tr>
							<td width="50%" align="right">Patient ID<span class="mandatory">*</span></td>
							<td width="20%" align="left"><input type="text" 	class="input_field_medium validate[required,custom[onlyLetterNumber]]" id="patientId" maxlength="14" size="20" name="patientId" value="" /></td>	
							<td width="10%" align="left"><input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/></td>
							<td width="10%" align="left"><input name="print" type="submit" 	value="Print" id="Print" onclick="set('billReprint');" /></td>
							<td width="10%" align="left" id="rePrint" style="display:none;"><input name="Reprint" type="button" value="Remove Duplicate Mark" id="Reprint" onclick="rePrint();"/></td>
							<td width="10%" align="left" id="duplicatePrint" style="display:none;"><input name="duPrint" type="button" value="Duplicate Mark" id="duPrint" onclick="duplicateReprint();"/></td>
							<input type="hidden" id="dispatch" name="dispatch">
							<input type="hidden" id="receiptId" name="receiptId">
							<input type="hidden" id="billno" name="billno">
							<input type="hidden" id="printCount" name="printCount">
						</tr>
					</table>
				</form>				
			</div>
		</div>
	</body>	
