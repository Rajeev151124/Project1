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
			<%if(request.getAttribute("episodeId")!=null){
				
				String id = request.getAttribute("episodeId").toString(); %>
				document.getElementById("episodeId").value='<%=id%>';
				
				printFile1('<%=id%>');
	<%		}  %>	
			$("#saveForm").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
		});
		
		function printFile1(recId){
				var wind1="";
				//wind1 = window.open("Prints/Payment"+recId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1 = window.open("Prints/Payment"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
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
				source: "ajaxAction.do?dispatch=searchPatientWiseReceipts1",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},		
				select: function( event, ui ) {
					$(" #patientId ").val( ui.item.id );
					$(" #episodeId ").val( ui.item.episode );
					$(" #episodeType ").val( ui.item.episodeType);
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
				.append( "<a>" + item.id + "-" + item.episode+ "-" +item.episodeType+ "</a>" )
				.appendTo( ul );
				
			};	
		});
	</script>
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Insurance Cover letter</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="InsuranceCoverletterAction.do" method="post">
					<table width="60%" align="left" border="0">
						<tr>
							<td width="50%" align="right">Patient ID<span class="mandatory">*</span></td>
							<td width="20%" align="left"><input type="text" 	class="input_field_medium validate[required,custom[onlyLetterNumber]]" id="patientId" maxlength="14" size="20" name="patientId" value="" /></td>
							<td width="50%" align="right">Claim No.</td>
							<td width="20%" align="left"><input type="text"  id="claimNo" maxlength="14" size="20" name="claimNo" value="" /></td>	
							<td width="10%" align="left"><input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/></td>
							<td width="10%" align="left"><input name="print" type="submit" 	value="Print" id="Print" onclick="set('printInsuranceCoverletter');" /></td>
							<input type="hidden" id="dispatch" name="dispatch">
							<input type="hidden" id="episodeId" name="episodeId">
							<input type="hidden" id="episodeType" name="episodeType">
						</tr>
					</table>
				</form>				
			</div>
		</div>
	</body>	
