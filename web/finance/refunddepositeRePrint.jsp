<%@page import="org.apache.struts.Globals"%>
<%@page import="com.google.gson.JsonArray"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.PharmacyStockIssueItemTbl"%>
<%@ page import="com.cgsl.neura.bean.DrugsVo"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<% Utility util = Utility.getInstance(); 
%>
<html>
<head>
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
			wind1 = window.open("Prints/PaymentWaterMark"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind1.window.focus();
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
				document.saveForm.dispatch.value=target;
		}
			
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchDepositrefundPatientWiseReceipts",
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
</script>
</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Refund Deposit Reprint</h3>
                <form name="saveForm" id="saveForm" action="refunddepositeRePrintAction.do" method="post">
					<table width="60%" align="left" border="0">
						<tr>
							<td width="50%" align="right">Patient ID<span class="mandatory">*</span></td>
							<td width="20%" align="left"><input type="text" 	class="input_field_medium validate[required,custom[onlyLetterNumber]]" id="patientId" maxlength="14" size="20" name="patientId" value="" /></td>	
							<td width="10%" align="left"><input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/></td>
							<td width="10%" align="left"><input name="print" type="submit" 	value="Print" id="Print" onclick="set('DepositerefundbillReprint');" /></td>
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
		</div>
	</body>
					  