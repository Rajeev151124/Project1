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
			<%if(request.getAttribute("receiptId")!=null){
				
				String id = request.getAttribute("receiptId").toString(); %>
				document.getElementById("receiptId").value='<%=id%>';
				document.getElementById("rePrint").style.display="table-cell";
				//document.getElementById("duplicatePrint").style.display="table-cell";
				printFile1('<%=id%>');
	<%		}  %>	
	<%if(request.getAttribute("printDoctorPrescription")!=null){
				
				String id = request.getAttribute("printDoctorPrescription").toString(); %>
				
				printDoctorPrescriptionFile('<%=id%>');
	<%		}  %>	
			$("#saveForm").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
		});
		function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
		
		/* function printCanteenInv() {
				var canteenHdrId=document.getElementById("canteenMgmtHdrId").value;
					//alert(canteenHdrId);				
					var queryString 	= 	"";	 	 
					queryString 		= 	queryString +"canteenMgmtHdrId="+canteenHdrId;   
					MM_openBrWindow('printCanteenInvoice.jsp?'+queryString,'','width=250,height=450');	
			 } */
			 
			 function printCanteenInv() {
					var canteenHdrId = document.getElementById("canteenMgmtHdrId").value;
					if (canteenHdrId.trim() === "") {
						alert("Please enter Canteen Invoice ID.");
						return; 
					}
					var queryString = "";
					queryString = queryString + "canteenMgmtHdrId=" + canteenHdrId;
					MM_openBrWindow('printCanteenInvoice.jsp?' + queryString, '', 'width=250,height=450');
				}

		
		function rePrint(){
			var recId	= document.getElementById("canteenMgmtHdrId").value;
			var wind1="";
			wind1 = window.open("Prints/Payment"+recId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");		
			wind1.window.focus();
		}
		
		function resetServiceValue(){
			document.getElementById("canteenMgmtHdrId").value='';
			
		}
		
			
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#canteenMgmtHdrId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchCanteen",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 300
					});					
					},		
				select: function( event, ui ) {
					$(" #canteenMgmtHdrId ").val( ui.item.canteenMgmtHdrId );
					//document.getElementById("canteenMgmtHdrId").readOnly=true;
					$(" #payMode").val( ui.item.name );
					//document.getElementById("payMode").readOnly=true;
					$(" #totalAmt").val( ui.item.totalAmt );
					//document.getElementById("totalAmt").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("canteenMgmtHdrId").value='';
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
				.append( "<a>" + item.canteenMgmtHdrId + "-" + item.payMode + "-" + item.totalAmt + "</a>" )
				.appendTo( ul );
				
			};	
		});
		
			function coClear() {
			//document.getElementById("canteenMgmtHdrId").value="";
			//document.getElementById("canteenMgmtHdrId").readOnly=false;
			 document.getElementById("payMode").value="";
			document.getElementById("totalAmt").value="";
		}
		
		
		
	</script>
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Canteen Invoice Bill Reprint</h3>    
				</div>
				<form name="saveForm" id="saveForm" >
					<table width="60%" align="left" border="0">
						<tr>
							<td width="50%" align="right">Canteen Invoice ID<span class="mandatory">*</span></td>
							<td width="20%" align="left"><input type="text" 	class="input_field_medium validate[required,custom[onlyLetterNumber]]" id="canteenMgmtHdrId" maxlength="14" size="20" name="canteenMgmtHdrId" value="" /></td>	
							<td width="10%" align="left"><input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/></td>
							<td width="10%" align="left"><input name="print" type="submit" 	value="Print" id="Print" onclick="printCanteenInv()" /></td>
						    
			
							
							
							<input type="hidden" name="canteenMgmt" id="canteenMgmt"/>
							<input type="hidden" id="dispatch" name="dispatch">
							
						</tr>
					</table>
				</form>				
			</div>
		</div>
	</body>	
