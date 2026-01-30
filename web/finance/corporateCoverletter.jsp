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
a.link {
  border-width : 1px 1px 1px 1px;
  text-decoration : none;
  padding : 5px;
  border-color : #000000
}
</style>
	<script>
		
		
	/* 	function printFile1(recId){
				var wind1="";
				//wind1 = window.open("Prints/Payment"+recId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1 = window.open("Prints/CoverLetterPrint"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1.window.focus();
		} */
		
		/*function getCompanyName(value){
			$.ajax({
				type: "GET",
				url: "corporateCoverletterAction.do?dispatch=searchPayerName&patientId="+value,
				dataType:"json",
				success: function(data){
					if(data.CoverData.length){
						$.each(data.CoverData, function(i,data){
							document.getElementById("companyName").value = data.companyName;
						 });
					}
					
				}
			});
			
		}*/
		
		function set(target){
				document.saveForm.dispatch.value=target;
		}
		function resetServiceValue(){
			document.getElementById("patientId").value='';
			document.getElementById("episodeId").value='';
			document.getElementById("companyName").value='';
			document.getElementById("episodeType").value='';
			document.getElementById("patientId").readOnly=false;
		}
		function printDetails(value){
			var patId     = document.getElementById("patientId").value;
			var epsId     = document.getElementById("episodeId").value;
			var cmpyName  = document.getElementById("companyName").value;
			var admsnDate = document.getElementById("admissionDate").value;
			var patName	  = document.getElementById("patientName").value;
			var empName	  = document.getElementById("employeeName").value;
			var claimId	  = document.getElementById("claimIdNo").value;
			if(value=="Print"){
				window.open('printForLetterHeadCorporatePatients.jsp?patientId='+patId+"&episodeId="+epsId+"&companyName="+cmpyName+"&admissionDate="+admsnDate+"&patientName="+patName+"&employeeName="+empName+"&claimIdNo="+claimId,'','width=750,height=900,scrollbars=yes');	
			}else{
				window.open('letterHeadForCorporatePatients.jsp?patientId='+patId+"&episodeId="+epsId+"&companyName="+cmpyName+"&admissionDate="+admsnDate+"&patientName="+patName+"&employeeName="+empName+"&claimIdNo="+claimId,'','width=750,height=900,scrollbars=yes');	
			}
		}
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchPatientsForCorporateCoverLetter",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},		
				select: function( event, ui ) {
					$(" #patientId ").val( ui.item.id );
					$(" #episodeId ").val( ui.item.episode );
					$(" #episodeType ").val( ui.item.episodeType);
					$(" #companyName ").val( ui.item.companyName);
					$(" #admissionDate ").val( ui.item.admissionDate);
					$(" #patientName ").val( ui.item.name);
					$(" #employeeName ").val( ui.item.employeeName);
					$(" #claimIdNo ").val( ui.item.claimIdNo);
					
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
				.append( "<a>" + item.id + "-" +item.name+"-" +item.episode+ "-" +item.episodeType+ "-" +item.companyName+ "</a>" )
				.appendTo( ul );
				
			};	
		});
		$(document).ready(function() { 
			<%  if(request.getAttribute("status")!= null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Corporate letter', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		   <%	} 	%>
		   <%  if(request.getAttribute("status")!= null) { %>
					//document.getElementById("print").enabled=true;
					window.close();
		    <% }else{ %>
					//document.getElementById("print").disabled=true;
			<% } %>
		});
	</script>
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Corporate Cover letter</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="corporateCoverletterAction.do" method="post">
					<table width="60%" align="left" border="0">
						<tr>
							<td width="40%" align="right">Patient Id<span class="mandatory">*</span></td>
							<td width="20%" align="left"><input type="text"class="input_field_medium validate[required,custom[onlyLetterNumber]]" id="patientId" maxlength="14" size="20" name="patientId" value="" /></td>
							<td width="10%" align="left"><input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/></td>
							<td><input type="button" value="Save/Update" id="save" name="save" onclick="printDetails(this.value)"/></a></td> 
							<td><input type="button" value="Print" id="print" name="print" onclick="printDetails(this.value)" /></a>
							<input type="hidden" id="episodeId" name="episodeId">
							<input type="hidden" id="episodeType" name="episodeType">
							<input type="hidden" id="companyName" name="companyName">
							<input type="hidden" id="employeeName" name="employeeName">
							<input type="hidden" id="claimIdNo" name="claimIdNo">
							<input type="hidden" id="admissionDate" name="admissionDate">
							<input type="hidden" id="patientName" name="patientName">
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />  
							
						</tr>
					</table>
				</form>				
			</div>
		</div>
	</body>	
