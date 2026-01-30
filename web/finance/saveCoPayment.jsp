<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientPaymentApportionmentTbl" %>
<%@ page import="com.cgsl.neura.bean.CoPayerBillTbl" %>
<%@ page import="java.text.DecimalFormat"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.CoPayerBillTbl" scope="page" />
<% 
   UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
   DecimalFormat df     	= 	new DecimalFormat("#0.00");
   %>
 
	<head>
		
		
		<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
	
		<style>
			A:link {color:black;}
			A:visited {color:black;}
			A:active {color:black;}
			A:hover {color: red;}
		</style>
		<script>
		 function set(target) {
				document.copayerForm.dispatch.value	=	target;	
				document.copayerForm.submit();
			}
		
		
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "saveCoPayAction.do?dispatch=searchPatient",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},		
				select: function( event, ui ) {
					$(" #patientId").val( ui.item.patId);
					$(" #patName").val( ui.item.patName);	
					$(" #episodeId").val( ui.item.epiId);	
					$(" #totamt").val( ui.item.tot);	
						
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
				.append( "<a>" + item.patId + "-" + item.patName + "-" + item.epiId+"-"+ item.tot+"</a>" )
				.appendTo( ul );
				
			};	
			
		});
		
		
		function coClear() {
			document.getElementById("patientId").value="";
			 document.getElementById("patName").value="";
			document.getElementById("episodeId").value="";
			document.getElementById("totamt").value="";		
			document.getElementById("pharmacyAmt").value="";		
			document.getElementById("patientId").readOnly=false;
			document.getElementById("patName").readOnly=false;
			document.getElementById("episodeId").readOnly=false;
			document.getElementById("totamt").readOnly=false;
		}
		
		$(document).ready(function() {			
		<% if(request.getAttribute("status")!=null){
			String status =(String)request.getAttribute("status");%>
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Co Pay Bill ', 
				message:  '<%=status%>', 
				timeout:   2000 
			});
		<%  }  if(request.getAttribute("amount")!=null){
				Double amt =(Double)request.getAttribute("amount");%>
				document.getElementById("pharmacyAmt").value='<%=Math.round(amt)%>';		
		<%  }  if(request.getAttribute("patName")!=null){
				String patName = (String)request.getAttribute("patName");%>
				document.getElementById("patName").value='<%=patName%>';		
		<%  }  if(request.getAttribute("patientId")!=null){
				String patientId = (String)request.getAttribute("patientId");%>
				document.getElementById("patientId").value='<%=patientId%>';		
		<%  }  if(request.getAttribute("episodeId")!=null){
				String episodeId = (String)request.getAttribute("episodeId");%>
				document.getElementById("episodeId").value='<%=episodeId%>';		
		<%  }  if(request.getAttribute("totAmt")!=null){
				Double totAmt = (Double)request.getAttribute("totAmt");%>
				document.getElementById("totamt").value='<%=totAmt%>';		
		<%  } %>
		loadValues();
		});
		
		
		
		function loadValues() {
		
			<%		if(request.getAttribute("formBean") != null) {
						form 	=	(CoPayerBillTbl) request.getAttribute("formBean");
					} if(form.getPatientDetailsTbl() != null) { %>
						$("#patientId").val('<%=form.getPatientDetailsTbl().getPatientId()%>');
						$("#patName").val('<%=form.getPatientDetailsTbl().getFirstName()+form.getPatientDetailsTbl().getLastName()%>');
			<%		} if(form.getEpisodeDetailsTbl() != null) { %>	
						$("#episodeId").val('<%=form.getEpisodeDetailsTbl().getEpisodeId()%>');
			<%		}if(form.getTotAmt() != null) { %>	
						$("#totamt").val('<%=df.format(form.getTotAmt())%>');
			<%		}if(form.getCoPayLabel() != null) { %>	
						$("#coPayLabel").val('<%=form.getCoPayLabel()%>');
			<%		} if(form.getCoPayAmt() != null) { %>	
						$("#coamt").val('<%=df.format(form.getCoPayAmt())%>');
			<%		}if(form.getCoPayPer() != null) { %>	
						$("#coamtPer").val('<%=form.getCoPayPer()%>');
			<%		}if(form.getMouLabel() != null) { %>	
						$("#mouLabel").val('<%=form.getMouLabel()%>');
			<%		}if(form.getMouAmt() != null) { %>	
						$("#mouamt").val('<%=df.format(form.getMouAmt())%>');
			<%		}if(form.getMouPer() != null) { %>	
						$("#mouamtPer").val('<%=form.getMouPer()%>');
			<%		}if(form.getDiffAmtLabel()!= null) { %>	
						$("#diffLabel").val('<%=form.getDiffAmtLabel()%>');
			<%		}if(form.getDiffAmt() != null) { %>	
						$("#diffLabelamt").val('<%=df.format(form.getDiffAmt())%>');
			<%		}if(form.getDiffAmtPer() != null) { %>	
						$("#diffPer").val('<%=form.getDiffAmtPer()%>');
			<%		}if(form.getSplConLabel() != null) { %>	
						$("#splLabel").val('<%=form.getSplConLabel()%>');
			<%		}if(form.getSplConAmt() != null) { %>	
						$("#splamt").val('<%=df.format(form.getSplConAmt())%>');
			<%		}if(form.getSplConPer() != null) { %>	
						$("#splPer").val('<%=form.getSplConPer()%>');
			<%		}if(form.getOrganizationDueAmt() != null) { %>	
						$("#organizationAmt").val('<%=df.format(form.getOrganizationDueAmt())%>');
			<%		}if(form.getPharmacyAmt() != null) { %>	
						$("#pharmacyAmt").val('<%=df.format(form.getPharmacyAmt())%>');
			<%		}if(request.getAttribute("buttonText") != null) {	
						if(request.getAttribute("buttonText").equals("update")) {	%>								
							$("#coPayId").val('<%=form.getCoPayId()%>');
							document.getElementById("calPharmAmt").style.display = 'none';
			<%		}
				} %>
	 }
	 
	 
	 
	 function GetPercentage(){
		var coAmt = 0;
		var TotAmt = 0;	
		var percentage	=	0;										
		if(document.getElementById('totamt').value!=""){
			TotAmt = parseFloat(document.getElementById('totamt').value);
		}
		if( document.getElementById('coamt').value!=""){
			coAmt = parseFloat(document.getElementById('coamt').value);
			if(coAmt>TotAmt){
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Co Pay', 
					message:  'Please Enter Less Than TotAmt', 
					timeout:   2000 
				});
				return false;
			}
		}
		if(TotAmt >0 && coAmt>0){
		  var percentage=(parseFloat((coAmt*100)/TotAmt)); 
		  document.getElementById('coamtPer').value=percentage.toFixed(2);         
		}else{
			document.getElementById('coamtPer').value=percentage.toFixed(2);
		}
	}
	 
	 
	 function GetPercentage1(){
		var mouDiffAmt = 0;
		var TotAmt = 0;	
		var percentage	=	0;
        var coPayAmt  = 0;		
		var pharmacyAmt  = 0;		
		var mouAmt = 0 ;
		var  perc1  = 0;
 		if(document.getElementById('totamt').value!=""){
			TotAmt = parseFloat(document.getElementById('totamt').value);
		}
		if(document.getElementById('coamt').value!=""){
			coPayAmt = parseFloat(document.getElementById('coamt').value);
		}
		if(document.getElementById('pharmacyAmt').value!=""){
			pharmacyAmt = parseFloat(document.getElementById('pharmacyAmt').value);
		}
		mouDiffAmt = Number(TotAmt)-Number(pharmacyAmt);
		if(document.getElementById('mouamt').value!=""){
			perc1 = parseFloat(document.getElementById('mouamt').value);
			if(perc1>mouDiffAmt){
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Co Pay', 
					message:  'Please Enter Less Than Calculate Amount ', 
					timeout:   2000 
				});
				return false;
			}
		}
		if(TotAmt >0 && mouDiffAmt>0){
		  var percentage=(parseFloat((perc1*100)/mouDiffAmt)); 
		  document.getElementById('mouamtPer').value=percentage.toFixed(2);        
		}else{
			document.getElementById('mouamtPer').value=percentage.toFixed(2);
		}
	}
	
	
	function GetPercentage2(){
		var diffAmt = 0;
		var TotAmt = 0;	
		var percentage	=	0;										
		if(document.getElementById('totamt').value!=""){
			TotAmt = parseFloat(document.getElementById('totamt').value);
		}
		if( document.getElementById('diffLabelamt').value!=""){
			diffAmt = parseFloat(document.getElementById('diffLabelamt').value);
			if(diffAmt>TotAmt){
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Co Pay', 
					message:  'Please Enter Less Than TotAmt', 
					timeout:   2000 
				});
				return false;
			}
		}
	//	if(TotAmt >0 && diffAmt>0){
	//	  var percentage=(parseFloat((diffAmt*100)/TotAmt));  
		  //document.getElementById('diffPer').value=Math.round(percentage);         
	//	}else{
		//	document.getElementById('diffPer').value=Math.round(percentage);
	//	}
	}
	 
	 
	 function GetPercentage3(){
		var splAmt = 0;
		var TotAmt = 0;	
		var percentage	=	0;										
		if(document.getElementById('totamt').value!=""){
			TotAmt = parseFloat(document.getElementById('totamt').value);
		}
		if( document.getElementById('splamt').value!=""){
			splAmt = parseFloat(document.getElementById('splamt').value);
			if(splAmt>TotAmt){
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Co Pay', 
					message:  'Please Enter Less Than TotAmt', 
					timeout:   2000 
				});
				return false;
			}
		}
		//if(TotAmt >0 && splAmt>0){
		//  var percentage=(parseFloat((splAmt*100)/TotAmt)); 
		//  document.getElementById('splPer').value=Math.round(percentage);         
		//}else{
		//	document.getElementById('splPer').value=Math.round(percentage);
		//}
	}
	 
	 
	 
	 
	 function GetPercentage4(){										
		var perc1 = 0;
		var TotAmt = 0;
		var coPayPer=0;
		if(document.getElementById('totamt').value!=null){
			TotAmt = parseFloat(document.getElementById('totamt').value);
		}
		if(document.getElementById('coamtPer').value!=""){
			perc1 = parseFloat(document.getElementById('coamtPer').value);
			if(perc1>100){
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Co Pay', 
					message:  'Please Enter Below 100%', 
					timeout:   2000 
				});
				document.getElementById('coamtPer').value=""
				document.getElementById('coamt').value=""
				return false;
			}
		}										
		if(perc1 >0 && TotAmt>0){        
		  coPayPer=(Math.round(parseFloat(TotAmt*(perc1/100))));        
		  document.getElementById('coamt').value=coPayPer;         
		}else{
			document.getElementById('coamt').value=coPayPer;
		}
		
	}
	
	function GetPercentage5(){										
		var perc1 = 0;
		var TotAmt = 0;
		var mouPayPer=0;
		var coPayAmt = 0;
		var pharmacyAmt=0;
		var mouDiffAmt=0;
		
		if(document.getElementById('totamt').value!=null){
			TotAmt = parseFloat(document.getElementById('totamt').value);
		}
		if(document.getElementById('coamt').value!=""){
			coPayAmt = parseFloat(document.getElementById('coamt').value);
		}
		if(document.getElementById('pharmacyAmt').value!=""){
			pharmacyAmt = parseFloat(document.getElementById('pharmacyAmt').value);
		}
		if(document.getElementById('mouamtPer').value!=""){
			perc1 = parseFloat(document.getElementById('mouamtPer').value);
			if(perc1>100){
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Co Pay', 
					message:  'Please Enter Below 100%', 
					timeout:   2000 
				});
				document.getElementById('mouamtPer').value="";
				document.getElementById('mouamt').value="";
				return false;
			}
		}	
		mouDiffAmt = Number(TotAmt)-Number(pharmacyAmt);		
		if(perc1 >0 && mouDiffAmt>0){        
		  mouPayPer=(Math.round(parseFloat(mouDiffAmt*(perc1/100))));        
		  document.getElementById('mouamt').value=mouPayPer;         
		}else{
			document.getElementById('mouamt').value=mouPayPer;
		}
		
	}
	
	
	function GetPercentage6(){										
		var perc1 = 0;
		var TotAmt = 0;
		var diffPayPer=0;
		if(document.getElementById('totamt').value!=null){
			TotAmt = parseFloat(document.getElementById('totamt').value);
		}
		if(document.getElementById('diffPer').value!=""){
			perc1 = parseFloat(document.getElementById('diffPer').value);
			if(perc1>100){
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Co Pay', 
					message:  'Please Enter Below 100%', 
					timeout:   2000 
				});
				return false;
			}
		}										
		if(perc1 >0 && TotAmt>0){        
		  diffPayPer=(Math.round(parseFloat(TotAmt*(perc1/100))));        
		  document.getElementById('diffLabelamt').value=diffPayPer;         
		}else{
			document.getElementById('diffLabelamt').value=diffPayPer;
		}
		
	}
	
	function GetPercentage7(){										
		var perc1 = 0;
		var TotAmt = 0;
		var splPayPer=0;
		if(document.getElementById('totamt').value!=null){
			TotAmt = parseFloat(document.getElementById('totamt').value);
		}
		if(document.getElementById('splPer').value!=""){
			perc1 = parseFloat(document.getElementById('splPer').value);
			if(perc1>100){
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Co Pay', 
					message:  'Please Enter Below 100%', 
					timeout:   2000 
				});
				return false;
			}
		}										
		if(perc1 >0 && TotAmt>0){        
		  splPayPer=(Math.round(parseFloat(TotAmt*(perc1/100))));        
		  document.getElementById('splamt').value=splPayPer;         
		}else{
			document.getElementById('splamt').value=splPayPer;
		}
		
	}
	 
	 
	function dueAmt() {
		 var coAmt = document.getElementById('coamt').value;
		 var mouAmt= document.getElementById('mouamt').value;
		 var splAmt = document.getElementById('splamt').value;
		 var diffAmt = document.getElementById('diffLabelamt').value;
		 var totAmt = document.getElementById('totamt').value;
		 var pharmacyAmt = document.getElementById('pharmacyAmt').value;
		  var  total = 0;	
										   
		total = Number(coAmt)+Number(mouAmt)+Number(splAmt)+Number(diffAmt);
	
		if(totAmt>total){
				total = totAmt - total;	
				document.getElementById("organizationAmt").value= Math.round(total);	
		}
	}
	 function validateInput(input){
		 const regex =/^\d*\.?\d{0,2}$/;
		 if(!regex.test(input.value)){
			 input.value = input.value.slice(0,-1);
		 }
	 }
	 function validateTextArea(input){
		const regex =/^[a-zA-Z\s-_]*$/;
		 if(!regex.test(input.value)){
			 input.value = input.value.slice(0,-1);
		 } 
	 }
		</script>
		
		
	</head>
	<body>	
	<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Co-Payer Bill</h3>
				</div>
		<form name="copayerForm" id="copayerForm"  method="post" action="saveCoPayAction.do">	
									<table width="100%" border="0">
										<tr>
											<td colspan="11"> 
												<table width="100%" border="0">
													<tr>
														<td width="20%" align="right">Patient Id<span class="mandatory">*</span></td>
														<td width="20%"><input type="text" id="patientId" name="patientId" size="15"  class="input_field_medium validate[optional]">
														    <input type="button" width="10" id="clear" name="clear" value="Clear" onClick="coClear();"></td>
														<td  width="20%" align="right">Patient Name </td>
														<td><input type="text" id="patName" name="patName" readOnly></td>
														<td  width="20%" align="right">Episode Id</td>
														<td width="20%"> <input type="text" id="episodeId" name="episodeId" readOnly>
														</td>
													</tr>														
													<tr>														
														<td  width="25%" align="right">Total Amount</td>
														<td width="25%" ><input type="text" id="totamt" name="totamt" readOnly>
														<input type="button" name="calPharmAmt" id="calPharmAmt" value="Cal Pharmacy" onClick="set('getPharmacyAmt');">
														</td>
														
														<td  width="25%" align="right">Pharmacy Amount</td>
														<td><input type="text" id="pharmacyAmt" name="pharmacyAmt" oninput="validateInput(this)"></td>
													</tr>														
													<tr> 	
                                                        <td width="75%" align="right">Co-Pay Label</td>
														<td><textarea  id="coPayLabel" name="coPayLabel" oninput="validateTextArea(this)"></textarea>
														</td>
														<td width="5%" align="right">Co-Pay Amount</td>
														<td><input type="text"  id="coamt" name="coamt" oninput="validateInput(this)" onblur="GetPercentage();dueAmt()";/></td>
													
														<td width="15%" align="right">Co-Pay Percentage</td>
														<td><input type="text" id="coamtPer" name="coamtPer" oninput="validateInput(this)" onblur="GetPercentage4(),dueAmt()";/></td>
														
													</tr>
													<tr> 	
                                                        <td width="75%" align="right">MOU Label</td>
														<td><textarea  id="mouLabel" name="mouLabel" oninput="validateTextArea(this)"></textarea>
														</td>
														<td width="5%" align="right">MOU Amount</td>
														<td><input type="text"  id="mouamt" name="mouamt" oninput="validateInput(this)" onblur="GetPercentage1(),dueAmt()"; /></td>
													
														<td width="15%" align="right">MOU Percentage</td>
														<td><input type="text" id="mouamtPer" name="mouamtPer" oninput="validateInput(this)" onblur="GetPercentage5(),dueAmt()";/></td>
														
													</tr>
													<tr> 	
                                                        <td width="75%" align="right">Difference Amount Label</td>
														<td><textarea  id="diffLabel" name="diffLabel" oninput="validateTextArea(this)"></textarea>
														</td>
														<td width="5%" align="right">Difference Amount</td>
														<td><input type="text"  id="diffLabelamt" name="diffLabelamt" oninput="validateInput(this)" onblur="GetPercentage2(),dueAmt()"; /></td>
													
														<!-- <td width="15%" align="right">Difference Percentage</td>
														<td><input type="text" id="diffPer" name="diffPer" onblur="GetPercentage6(),dueAmt()";/></td>
														 -->
													</tr>
													<tr> 	
                                                        <td width="75%" align="right">Spl. Concession Label</td>
														<td><textarea  id="splLabel" name="splLabel" oninput="validateTextArea(this)"></textarea>
														</td>
														<td width="5%" align="right">Spl. Concession Amount</td>
														<td><input type="text"  id="splamt" name="splamt" oninput="validateInput(this)" onblur="GetPercentage3(),dueAmt()"; /></td>
													
														<!-- <td width="15%" align="right">Spl Concession Percentage</td>
														<td><input type="text" id="splPer" name="splPer"  onblur="GetPercentage7(),dueAmt()";/></td> -->
													</tr>
													
													<tr>
													<td align="right">Organization Due Amount </td>
													<td><input type="text" id="organizationAmt" name="organizationAmt" readOnly>
													</td></tr>
													<tr>
														<td colspan="100" align="right">
														
												<%	if(request.getAttribute("buttonText") != null) {	
												 	  if(request.getAttribute("buttonText").equals("update")) {	%>
										      <!--   <input type="submit" id="update" name="update" value="Update" onclick="set('update')" /> -->
												<%	}
												    	} else {	%>
												  <input type="button" width="10" id="save" name="save" value="save" onClick="set('saveCoPayBill');">
												<% 			}  	%>
												</td>
													</tr>
												</table>
											</td>
										</tr>										
									</table>
								
										<input type="hidden" id="dispatch" name="dispatch" />
										<input type="hidden" id="coPayId" name="coPayId" />
								</form>
	</body>