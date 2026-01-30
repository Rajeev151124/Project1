<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="com.cgsl.neura.finance.PaymentDAO"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="com.cgsl.neura.bean.PaymentDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.MaterialGroupAmountVO" %>
<%@ page import="java.util.*"%>
<%@ page import="java.text.SimpleDateFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%Utility util = Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" scope="page" />
<jsp:useBean id="episodeForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page"/>
<style>
.amount1{
padding-right:70px;
}
</style>
	<script>
		$(document).ready(function(){ 
			<%if(request.getAttribute("receiptIdMed")!=null){
				
				String id = request.getAttribute("receiptIdMed").toString();
				String pid=	request.getAttribute("patientId").toString();
				String fType = request.getAttribute("medCouncel").toString();%>
				document.getElementById("receiptId").value='<%=id%>';
				document.getElementById("patientId").value='<%=pid%>';
				document.getElementById("fcType").value='<%=fType%>';
				//document.getElementById("RePrintmed").style.display="table-cell";
				//document.getElementById("duplicatePrint").style.display="table-cell";
				search1();
				printFile1('<%=id%>');
	<%		} else if(request.getAttribute("receiptIdSur")!=null){
							String id = request.getAttribute("receiptIdSur").toString();
							String pid=	request.getAttribute("patientId").toString();
							String fType = request.getAttribute("SurCouncel").toString();%>
							document.getElementById("receiptId").value='<%=id%>';
							document.getElementById("patientId").value='<%=pid%>';
							document.getElementById("fcType").value='<%=fType%>';
							//document.getElementById("RePrintSur").style.display="table-cell";
							//document.getElementById("duplicatePrint").style.display="table-cell";
							search1();
							printFile2('<%=id%>');
				<%		}  else if(request.getAttribute("receiptIdNonSur")!=null){
							
							String id = request.getAttribute("receiptIdNonSur").toString();
							String pid=	request.getAttribute("patientId").toString();
							String fType = request.getAttribute("SurNonCouncel").toString();%>
							document.getElementById("receiptId").value='<%=id%>';
							document.getElementById("patientId").value='<%=pid%>';
							document.getElementById("fcType").value='<%=fType%>';
							//document.getElementById("RePrintSurnon").style.display="table-cell";
							//document.getElementById("duplicatePrint").style.display="table-cell";
							search1();
							printFile3('<%=id%>');
				<%		}  %>	
			$("#saveForm").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
		});
		
		function printFile1(recId){
				var wind1="";
				wind1 = window.open("Prints/MedicalCounsellingReprint"+recId+".pdf","Report","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
			wind1.window.focus();
		}
		function printFile2(recId){
				var wind1="";
					wind1 = window.open("Prints/SurgicalCounsellingReprint"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
			wind1.window.focus();
		}
		function printFile3(recId){
				var wind1="";
				wind1 = window.open("Prints/NonSurgicalCounsellingReprint"+recId+".pdf","Report2","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
			wind1.window.focus();
		}
		
		/*function rePrintSurNon(){
			var recId	= document.getElementById("receiptId").value;
			var wind1="";
				wind1 = window.open("Prints/NonSurgicalCounsellingReprint"+recId+".pdf","Report2","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
			wind1.window.focus();
		}
		function rePrintMed(){
			var recId	= document.getElementById("receiptId").value;
			var wind1="";
				wind1 = window.open("Prints/MedicalCounsellingReprint"+recId+".pdf","Report","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
			wind1.window.focus();
		}
		function rePrintSur(){
			var recId	= document.getElementById("receiptId").value;
			var wind1="";
			wind1 = window.open("Prints/SurgicalCounsellingReprint"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,height=650, width=700,resizable=yes,top=10,left=10,menubar=yes");
			wind1.window.focus();
		}
		function duplicateReprint(){
			var recId	= document.getElementById("receiptId").value;
			var wind1="";
			wind1 = window.open("Prints/FinacialCounsellingWaterMark"+recId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind1.window.focus();
		}*/
		function resetServiceValue(){
			document.getElementById("patientId").value='';
			document.getElementById("fcType").value='';
			document.getElementById("fromDate").value='';
			document.getElementById("toDate").value='';
			document.getElementById("patientId").readOnly=false;
			//document.getElementById("RePrintmed").style.display="none";
			//document.getElementById("RePrintSur").style.display="none";
			//document.getElementById("RePrintSurnon").style.display="none";
		}
		function set(target){
				document.saveForm.dispatch.value=target;
		}
		function search1(){
			if(document.getElementById('patientId').value!="" && document.getElementById('fcType').value!=""){
				document.getElementById("financialCounsel").style.display="table";
				var patientId	=	document.getElementById('patientId').value;
				var fromDate	=	document.getElementById('fromDate').value;
				var toDate	=	document.getElementById('toDate').value;
				var fcType		=document.getElementById('fcType').value;
				var oTable1 	= 	$("#financialCounsel").dataTable();
				oTable1.fnDestroy();
				oTable			=	$("#financialCounsel").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "financialCounsellingRePrintAction.do?dispatch=searchPatientByFinancialCounsel&patientId="+patientId+"&fromDate="+fromDate+"&toDate="+toDate+"&fcType="+fcType,
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns": [	
																{ "sName": "patientId" },
																{ "sName": "patName"},
																{ "sName": "gender"},
																{ "sName": "fcId"},
																{ "sName": "amount"},
																{ "sName": "date"},
																{ "sName": "genby"}
															 ],
										});
			}				
		}
		$("#financialCounsel tbody tr").live('click',function (event) {
			$(oTable.fnSettings().aoData).each(function () {
				$(this.nTr).removeClass('row_selected');
			});
			$(event.target.parentNode).addClass('row_selected');
			var aData = oTable.fnGetData(this); // get datarow
			/*assign a value to display*/
			if (null != aData) {  // null if we clicked on title row
				document.getElementById("patientId").value	=	aData[0];
				document.getElementById("fcId").value	=	aData[3];
			}
			document.saveForm.dispatch.value	=	'fcReprint';
			$('#saveForm').trigger('submit');
		});
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchPatient",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},		
				select: function( event, ui ) {
					$(" #patientId ").val( ui.item.id );
					$(" #patientName ").val( ui.item.name);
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
				.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "</a>" )
				.appendTo( ul );
				
			};	
		});
		
		$(function() {
				$('#fromDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#toDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
			});	
	</script>
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Financial Counselling Reprint</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="financialCounsellingRePrintAction.do" method="post">
					<table width="100%" align="left" border="0">
						<tr>
							<td width="16%" align="left">Patient ID<span class="mandatory">*</span></td>
							<td width="13%" align="right"><input type="text" 	class="input_field_medium validate[required,custom[onlyLetterNumber]]" id="patientId" maxlength="14" size="20" name="patientId" value="" /></td>
							<td width="25%" align="left" >Counselling Type<span class="mandatory">*</span></td>
								  <td width="12%" align="right"><select id="fcType"  name="fcType" class="input_field_mdropdown validate[required]" >
                                      <option  value="">Select</option>
                                      <option value="medCouncel">Medical Counselling</option>
												<option value="SurCouncel">Surgiacal Counselling(Package)</option>
												<option value="SurNonCouncel">Surgiacal Counselling(Non-Package)</option>
                                    </select></td>
							<td width="18%" align="left">From Date</td>
							<% 	Date d1= new Date();
								SimpleDateFormat sdf11	=	new SimpleDateFormat("dd/MM/yyyy");
								String currDate1=sdf11.format(d1);	%>
							<td align="right"><input type="text" id="fromDate" name="fromDate" value="<%=currDate1%>"  style="background-color: #FFFFFF;" class="input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker" /></td>
							<td width="11%" align="left">To Date</td>
							<% Date d= new Date();
								SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
								String currDate=sdf1.format(d);	%>
							<td align="right"><input type="text" id="toDate" name="toDate" value="<%=currDate%>" style="background-color: #FFFFFF;" class="input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker" /></td>
							<td width="10%" align="left" ><input name="search" type="button" 	value="Search" id="search" onclick="search1()" /></td>
							<td width="10%" align="left"><input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/></td>
							
							<!--<%if(request.getAttribute("receiptIdMed")!=null){%>
							<td width="10%" align="left" id="RePrintmed" style="display:none;"><input name="rePrintmed" id="rePrintmed" type="button" value="RePrint" onclick="rePrintMed();"/></td>
							<%}else if(request.getAttribute("receiptIdSur")!=null){%>
							<td width="10%" align="left" id="RePrintSur" style="display:none;"><input name="rePrintsur" id="rePrintsur" type="button" value="RePrint" onclick="rePrintSur();"/></td>
							<%}else{%>
								<td width="10%" align="left" id="RePrintSurnon"  style="display:none;"><input name="rePrintsurNon" id="rePrintsurNon" type="button" value="RePrint" onclick="rePrintSurNon();"/></td>
							<%}%>-->
							<!--<td width="10%" align="left" id="duplicatePrint" style="display:none;"><input name="duPrint" type="button" value="Duplicate Mark" id="duPrint" onclick="duplicateReprint();"/></td>	-->
							<table id="financialCounsel" class="display" style="display:none;">
								<thead>
									<tr>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Gender</th>
										<th>Counselling Id</th>
										<th>Estimated Amount</th>
										<th>Financial Counselling Date</th>
										<th>Generated By</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<input type="hidden" id="dispatch" name="dispatch">
							<input type="hidden" id="printCount" name="printCount">
							<input type="hidden" id="fcId" name="fcId">
							<input type="hidden" id="fcType" name="fcType">
							<input type="hidden" id="receiptId" name="receiptId">
						</tr>
					</table>
				</form>				
			</div>
		</div>
	</body>	
