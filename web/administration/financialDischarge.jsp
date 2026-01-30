<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.FinancialDischargeOutputVO"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<% Utility util = Utility.getInstance(); %>
<%@ page import="com.cgsl.neura.bean.MaterialGroupAmountVO"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.FinancialDischargeOutputVO" scope="page" />
<!DOCTYPE html>
<html lang="en" dir="ltr" xml:lang="en" xmlns="http://www.w3.org/1999/xhtml">
	<HEAD>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<TITLE>Financial Discharge</TITLE>
		<META http-equiv="Content-Type" content="text/html" charset="utf-8">
		<script>
		function checkQuote(){
			if(event.keyCode == 39) {//single quotes
	            event.keyCode = 0;
	            return false;
	        }
	        if(event.keyCode == 34) {//double quotes
	            event.keyCode = 0;
	            return false;
	        }
	        if(event.keyCode === 92) {//back slash
	            event.keyCode = 0;
	            return false;
	        }
		}
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 5000)
				document.financialdischarge.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			function conDischarge(target){
				//Authenticate code
				var flag1	=	false;
				/* var length = document.getElementById("length").value;
				for(var j=1;j<=length;j++){
					if((document.getElementById("authorize"+j).checked)){
						flag1= true;
					}
				} */
				var patientID = document.financialdischarge.patientID.value;
				var dueAmt = document.financialdischarge.totalDueAmt.value;
				if(dueAmt>0){
					flag1= true;
				}
				if(flag1){
					if(document.getElementById("authenticatedBy").value==""){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Authenticate', 
							message:  'Patient Need To Pay : '+dueAmt+'  Please Enter Authenticate Credentials', 
							timeout:   2000 
						});
						return false;
					}
				}
				
				if(flag1 && document.getElementById("dueRemark").value==""){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Authenticate Remark', 
						message:  'Please Enter Authorize Remark', 
						timeout:   2000 
					});
					return false;
				}
				
				/* if(dueAmt==0){
				}else{
					if(dueAmt<0){
						 jQuery.blockUI({ 
							theme:     true, 
							title:    'Financial Discharge', 
							message:  'Please Generate IP Refund : '+dueAmt, 
							timeout:   2000 
						});
						return false; 
					}else{
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Financial Discharge', 
							message:  'Patient Need To Pay : '+dueAmt, 
							timeout:   2000 
						});
						return false;
					}
				} */
				if(target!=""){
						$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 5000)
					document.financialdischarge.dispatch.value=target;
				}else{
						document.financialdischarge.dispatch.value="confirmDischargeNew";
				 	}
				return true;	
			}
		
			function GetValueFromChild(id,firstName,episodeId,epiosdeType,EpsiodeDate,Status) {				
				document.getElementById("patientID").value=id;
				document.getElementById("patientID").focus();
			}
			
			function MM_openBrWindowPatient(theURL,winName,features) {
				window.open(theURL,winName,features);
			}
			function MM_openBrWindow(theURL,winName,features) {
				window.open(theURL,winName,features);
			}
			
			$(document).ready(function(){
					$('#financialdischarge').validationEngine();
			<%	if(request.getAttribute("status") != null) {
				String status 	=	(String) request.getAttribute("status");   	%>
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Financial Discharge', 
					message:  '<%=status%>', 
					timeout:   2000 
				});
			<%	}if(request.getAttribute("patientId")!=null){
					String patientId=(String)request.getAttribute("patientId");
					String episodeId=(String)request.getAttribute("episodeId");%>
					document.getElementById("patientID").value='<%=patientId%>';
					document.getElementById("episodeID").value='<%=episodeId%>';
					document.getElementById('fetchServices').click();
					
			<%	}if(request.getAttribute("patientPdf")!=null && !request.getAttribute("patientPdf").equals("")){ %>
					MM_openBrWindow("Prints/"+'<%=request.getAttribute("patientPdf").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				<%	}%>
				$("#financialdischarge").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
			});
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientID" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchOpenEpisodeForMD",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 520
						});					
						},		
					select: function( event, ui ) {
						$(" #patientID ").val( ui.item.id );
						document.getElementById("patientID").readOnly=true;
						$(" #episodeID ").val( ui.item.episode );
						document.getElementById("episodeID").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientID").value='';
							document.getElementById("episodeID").value='';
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile + "-" +item.episode+ " </a>" )
					.appendTo( ul );
					
				};	
				
			});
			/* function printFile(patientId){
				wind = window.open("Prints/FinDischargeBill"+patientId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			} */
			
			function subAmount(i){
				var groupAmount		=	parseFloat(document.getElementById("totalAmount"+i).value).toFixed(2);
				//alert(groupAmount);
				var pay		=	parseFloat(document.getElementById("totalDueAmt").value).toFixed(2);
				var discount		= 	parseFloat(document.getElementById("discountAmtGrp"+i).value).toFixed(2);
				var temp;
				if(document.getElementById("authorize"+i).checked){
					temp	=	parseFloat(pay-groupAmount)+discount;
					if(temp >= 0){
						document.getElementById("totalDueAmt").value	=	temp;
					}else{
						document.getElementById("authorize"+i).checked=false;
						alert("unable to Authorized..")
					}
				}else{
					/*var auth	=	parseFloat(document.getElementById("authAmt").value);
					document.getElementById("authAmt").value	=	auth - groupAmount;
					document.getElementById("totalDueAmt").value =	parseFloat(document.getElementById("totalDueAmt").value )+	groupAmount;*/
					temp	=	parseFloat((pay+groupAmount)-discount);
					document.getElementById("totalDueAmt").value	=	temp;
				}
				checkRemarkField(i);
			}	
			
			function checkRemarkField(iteration){
				var serLength	=	document.getElementById("length").value;
				for(var i=1;i <= serLength;i++){
					if(document.getElementById("authorize"+i).checked){
						$('#remark'+i).addClass('validate[required]');
					}else{
						$('#remark'+i).removeClass('validate[required]');
					}
				}
			}
			function resetServiceValues(){
				document.getElementById("patientID").value='';
				document.getElementById("patientID").readOnly=false;
				document.getElementById("episodeID").value='';
			}
			function addPayerAmtToDueAmt(){
				var actualDueAmt = document.getElementById("actualDueAmt").value;
				var payerAmt = document.getElementById("tpa1uAmt2").value;
 				var dueAmt = document.getElementById("totalDueAmt").value;
 				if(document.getElementById('isAddPayerAmtToDueAmt').checked){
					dueAmt = parseFloat(dueAmt)+parseFloat(payerAmt);
					document.getElementById("totalDueAmt").value = dueAmt.toFixed(2);;
 				}else{
					document.getElementById('isAddPayerAmtToDueAmt').checked = false;
					document.getElementById("totalDueAmt").value = parseFloat(actualDueAmt).toFixed(2);;
 				}
 				if(parseFloat(document.getElementById("totalDueAmt").value)>0){
					document.getElementById("dueRemarkRow").style.display = "table-row";
				}
  			}
			
		</script>
	<%
		String patientID = "",episodeID = "";
		String discount="",returnsAmt="",patPaidAmt="",tax="",vat="";
		double	creditnote		=	0;
		ArrayList servicesList = new ArrayList();
		if(request.getAttribute("servicesList")!=null){
			servicesList = (ArrayList)request.getAttribute("servicesList");
		}
		if(servicesList.size()>0 ){
			Iterator it = servicesList.iterator();
			while(it.hasNext()){
				FinancialDischargeOutputVO addVO = (FinancialDischargeOutputVO)it.next();	
				patientID  =  addVO.getPatientID();	
				episodeID  =  addVO.getEpisodeID();
				discount   =  new Double(addVO.getDiscount()).toString();
				returnsAmt =  new Double(addVO.getReturnsAmt()).toString();
				patPaidAmt =  addVO.getSpatPaidAmt();
				tax        =  new Double(addVO.getTax()).toString();
				vat        =  new Double(addVO.getVat()).toString();
				creditnote =	addVO.getCreditNote();
			}
		}%>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Financial Discharge</h3>    
				</div>
				<form name="financialdischarge" id="financialdischarge" action="savefinancialdischarge.do" method="post" > 
					<table width="100%">
						<tbody>
							<tr>
								<td width="50%" align="right">Patient ID:</td>
								<td width="50%" >
									<input type="text" id="patientID" name="patientID"  class="input_field_medium" value="<%=patientID%>" />
										<!-- <a href="javascript:PopupCenter('patientIPDSFS.jsp','111',835,650,'search'); ">
											<img border="0" src="images/icon_sfs.gif" class="icon">
										</a> -->
									<input type="submit" id="fetchServices" name="fetchServices" value="Fetch" onClick="set('fetchServices')"/>
									<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
								</td>
							</tr>
							<tr>
								<td width="50%" align=right>Episode Id:</td>
								<td ><input type="text" id="episodeID"  size="15" name="episodeID" class="input_field_medium" value="<%=episodeID%>" readonly="true"/></td>
							</tr>

					 <%
						double billAmt = 0;
						double tpaShareAmt = 0;
						if(servicesList.size()>0 ){
							 Iterator sit = servicesList.iterator();
							 while(sit.hasNext()){
								FinancialDischargeOutputVO addVO = (FinancialDischargeOutputVO)sit.next();
								  long sid = addVO.getServiceID();
								 // String service = util.getServiceDescFromId(addVO.getServiceID());
								  billAmt = billAmt + addVO.getNetPrice();
								  tpaShareAmt = tpaShareAmt + addVO.getTpaShare();
								  String payerPlanID = addVO.getPayerPlanID();
								  double tpa1share = 0; 
							}
						}
					%>	    
						<tr>
						  <td align="right">Bill Amount:</td>
						  <td ><input type="text"  id="billAmount"  size="11" name="billAmount" value="<%=Math.round(billAmt)%>" readonly="true"/></td>
						</tr>
						<script>
							var val	=	document.getElementById('billAmount').value;
							document.getElementById('billAmount').value	=	parseFloat(val).toFixed(2);
						</script>
						<tr>
						  <td align="right">Discount:</td>
						  <td ><input type="text"  id="discount"  size="11" name="discount" value="<%=discount%>" readonly="true"/></td>
						</tr>
						<tr>
						  <%
							double dis=0,rAmt=0,vAmt=0,tAmt=0,selfShare=0;
							if(!discount.equals(""))
								dis= new Double(discount).doubleValue();
							if(!returnsAmt.equals(""))
								rAmt= new Double(returnsAmt).doubleValue();
							if(!tax.equals(""))
								tAmt= new Double(tax).doubleValue();			
							if(!vat.equals(""))
								vAmt= new Double(vat).doubleValue();	
							double sum = dis+rAmt;
							//double netAmt = (billAmt+tAmt+vAmt) - sum;
							//double netAmt = (billAmt) - sum;
							double netAmt = ((billAmt*100) - (sum*100))/100;
							
							
						  %>	
						  <td align="right">Net Amount: </td>
						  <td ><input type="text"  id="netAmount"  size="11" name="netAmount" value="<%=Math.round(netAmt)%>" readonly="true"/></td>
						</tr>
						<script>
							var val1	=	document.getElementById('netAmount').value;
							document.getElementById('netAmount').value	=	parseFloat(val1).toFixed(2);
						</script>
						<% 	double tpashare1 = 0;
							double tpashare2 = 0;
							double tpashare3 = 0;
							try{
								Hashtable ht= util.getTPAListpayerForFinancialDischarge(patientID,episodeID);
								ArrayList listOfIds =(ArrayList)ht.get("Ids");
								String id=""; String desc="";
								String dummy = "";
								int temp =0;
								if(listOfIds!=null){
									for(int i=0;i<listOfIds.size();i++){
										id = listOfIds.get(i).toString();
										desc = ht.get(id).toString();
										if(servicesList.size()>0 ){
											Iterator sit = servicesList.iterator();
												while(sit.hasNext()){
													FinancialDischargeOutputVO addVO = (FinancialDischargeOutputVO)sit.next();	
													String payerPlanID = addVO.getPayerPlanID();	
													if(desc.equalsIgnoreCase("Self")|| desc.equalsIgnoreCase("CASH")){
														selfShare = selfShare + addVO.getPatientContribution();
													} if(i==0){
														tpashare1 = tpashare1+addVO.getTpaShare();
													} if(i==1){
														tpashare2 = tpashare2+addVO.getTpaShare2();
													} if(i==2){
														tpashare3 = tpashare3+addVO.getTpaShare3();
													}
												}
										}%> 
										<tr> 
										  <td width="50%" align="right"><%=desc%> Utilized Amount:</td>
										  <%if(desc.equalsIgnoreCase("Self")|| desc.equalsIgnoreCase("CASH")){%>
											 <td width="50%" ><input type="text"  id="tpa1uAmt1"  size="11" name="tpa1uAmt1" value="<%=selfShare%>" readonly="true"/></td>
											 <script>
												var val2	=	document.getElementById('tpa1uAmt1').value;
												if(val2!=''){
													document.getElementById('tpa1uAmt1').value	=	parseFloat(val2).toFixed(2);
												}
												
											</script>
										 <% 	temp = temp+1;
											}if(i==1){%>
													<%-- <td width="50%" ><input type="text"  id="tpa1uAmt2"  size="11" name="tpa1uAmt2" value="<%=tpashare1%>" readonly="true"/></td> --%>
													<td width="50%" >
													<input type="text"  id="tpa1uAmt2"  size="11" name="tpa1uAmt2" value="<%=tpashare1%>" readonly="true"/>
	 												(<input type="checkbox" id="isAddPayerAmtToDueAmt" name="isAddPayerAmtToDueAmt" onClick="addPayerAmtToDueAmt()" checked />Include Payer Amount In Total Due )
													</td>
													<script>
														var val3	=	document.getElementById('tpa1uAmt2').value;
														if(val3!=''){
															document.getElementById('tpa1uAmt2').value	=	parseFloat(val3).toFixed(2);
														}
														$(function() {
															 	addPayerAmtToDueAmt();
															});
													</script>
										<%		} 
											
										%>
										 
										</tr>
						<%			}
								} 
							}       
							catch(Exception ex){ex.printStackTrace();}
						%>
							
						<tr>
						  <td align="right">Patient Paid Amount:</td>
						  <td ><input type="text"  id="patPaidAmt"  size="11" name="patPaidAmt" value="<%=patPaidAmt%>" readonly="true"/></td>
						</tr>
						<%  if(creditnote!=0 && creditnote > 0){%>
								<tr>
								  <td align="right">Refund Amount:</td>
								  <td ><input type="text"  id="creditAmount"  size="11" name="creditAmount" value="<%=creditnote%>" readonly="true"/></td>
								</tr>
						<%  } %>
						
										  <%
						/*	double dis=0,rAmt=0,ppAmt=0, tAmt=0;
							if(!discount.equals(""))
								dis= new Double(discount).doubleValue();
							if(!returnsAmt.equals(""))
								rAmt= new Double(returnsAmt).doubleValue();
							if(!patPaidAmt.equals(""))
								ppAmt= new Double(patPaidAmt).doubleValue();
							if(!tax.equals(""))
								tAmt= new Double(tax).doubleValue();			
							double sum = dis+rAmt+ppAmt+tpaShareAmt;  */
							double ppAmt = 0;
							if(patPaidAmt!=null && !patPaidAmt.equals(""))
								ppAmt= new Double(patPaidAmt).doubleValue();
							double totPaidAmt=ppAmt+tpashare1+tpashare2+tpashare3;
							double totalDueAmt = 0.0;
							 if(creditnote!=0 && creditnote > 0){
							 	totalDueAmt = netAmt - totPaidAmt + creditnote;
							}else{
								totalDueAmt = netAmt - totPaidAmt;
							}
						//if(tpashare1 == 0 && request.getAttribute("ipPack")==null){
							if(request.getAttribute("totalAmount")!=null){
								MaterialGroupAmountVO vo	=	new MaterialGroupAmountVO();
								ArrayList al 				=	(ArrayList)request.getAttribute("totalAmount");
								%>
							<tr >
									<td colspan="6">
										<%if(tpashare1 == 0 && request.getAttribute("ipPack")==null){%>
											<table width="100%" style="display:none;" id="groupId">
										<%}else{%>
											<table width="100%" style="display:none;" id="groupId">
										<%}%>	
											<tr><td colspan="5"><fieldset class="step"><legend>Service Details</legend></fieldset></td></tr>
											<tr  class="hder" width="100%">
												<th width="200" align="center">S.No</th>
												<th width="400" align="center">Service Group Name</th>
												<th width="200" align="center">Amount</th>
												<th width="200" align="center">Authorize</th>
												<th width="200" align="center">remarks</th>
											</tr>
											<input type="hidden" id="length" name="length" value="<%=al.size()%>"/>
										<%
											int a=0;
											Double amtSum			=	0.0;
												for(int i=1; i<=al.size();i++){
												vo	=	(MaterialGroupAmountVO)al.get(i-1);%>
												<tr  width="100%">
													<input type="hidden" id="materialGroupId<%=i%>" name="materialGroupId<%=i%>" value="<%=vo.getMaterialGroupSpId()%>"/>
													<td width="200" align="center"><%=i%></td>
													<td width="400" align="left"><input type="text" id="materialGroupDesc<%=i%>" readonly="readonly" size="30" name="materialGroupDesc<%=i%>" value="<%=vo.getMaterialGroupSpDesc()%>"/></td>
													<td width="200" align="center"><input type="text" id="totalAmount<%=i%>" readonly="readonly" size="30" name="totalAmount<%=i%>" value="<%=vo.getTotalAmount()%>"/></td>
													<td width="200" align="center"><input type="checkbox" id="authorize<%=i%>" name="authorize<%=i%>" onclick="subAmount(<%=i%>)"/></td>
													<td width="200" align="center"><textarea cols="27" rows="2" value="" id="remark<%=i%>" name="remark<%=i%>" class="input_field_medium" maxLength="256" onkeypress="return checkQuote();"></textarea></td>
												</tr>
												<%	ArrayList al1 = null;
													Double discountAmtGroup	=	0.0;
													al1 = (ArrayList) request.getAttribute("serList");
													if (al1 != null) {
														Iterator it = al1.iterator();
														while (it.hasNext()) {
															a++;
															EpisodeServiceRenderedTbl EpiBean = (EpisodeServiceRenderedTbl) it.next();
																if((vo.getMaterialGroupSpId()).equals(EpiBean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId())){
																double sprice = EpiBean.getServicePrice()*EpiBean.getConfirmedQty();
																String serName= EpiBean.getMsMatServiceHeaderSpTbl().getMaterialDesc();
																discountAmtGroup	=	discountAmtGroup	+	EpiBean.getDisByService();
																amtSum				=	amtSum		+	EpiBean.getServicePrice();
																%>
																<tr  width="100%">
																	<td width="200"></td>
																	<td width="200" align="left"><%=serName%></td>
																	<%if(EpiBean.getDisByService()>0){%>
																		<td width="200" align="left"><%=sprice%>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%=EpiBean.getDisByService()%>(D)</td>
																	<%}else{%>
																		<td width="200" align="left"><%=sprice%></td>
																	<%}%>
																	<td width="200" align="left"></td>
																	<td width="200"></td>
																</tr>
														<%	}
														}
													}%>	
													<input type="hidden" id="discountAmtGrp<%=i%>" name="discountAmtGrp<%=i%>" value="<%=discountAmtGroup%>">
													<input type="hidden"  id="length"   name="length" value="<%=al.size()%>>" />
												<% 
												}
											}%>
											
										</table>
									</td>	
								</tr>
						</tbody>
						<tr id="dueRow" style="display:none">
						  <%-- <td align="center" colspan="7" >Total Due Amount:
						  <input type="text"  id="totalDueAmt"  size="11" name="totalDueAmt" value="<%=Math.round(totalDueAmt)%>"  readonly="true"/></td> --%>
						  <td align="right" >Total Due Amount:</td><td><input type="text"  id="totalDueAmt"  size="11" name="totalDueAmt" value="<%=Math.round(totalDueAmt)%>"  readonly="true"/>
						  <input type="hidden" name="actualDueAmt" id="actualDueAmt" value="<%=Math.round(totalDueAmt)%>" readonly /></td>
						</tr>
						<script>
							var val4	=	document.getElementById('totalDueAmt').value;
							if(val4!=''){
								document.getElementById('totalDueAmt').value	=	parseFloat(val4).toFixed(2);
							}
						</script>
						<tr  id="authRow" style="display:none">
						 <!--  <td align="center" colspan="7">Authorized Amount -->
						 <td align="right" >Authorized Amount:</td><td>
						 <input type="text"  id="authAmt"  size="11" name="authAmt" value="0.0"  readonly="true"/></td>
						</tr>
						<%-- <% if(totalDueAmt>0){%> --%>
						<!-- <tr>
						  <td align="center" colspan="7" ><label style="margin-bottom: 90px;margin-top: 500px;">Authorize Remark:<span class="mandatory">*</span></label><textarea style="resize: none; overflow-y: hidden;vertical-align:middle;" class="input_field_medium validate[max[256]]" id="dueRemark"  cols="20" rows="2" name="dueRemark" value=""></textarea></td> -->
						  <tr id="dueRemarkRow">
						  <td align="right" ><label style="margin-bottom: 90px;margin-top: 500px;">Authorize Remark:<span class="mandatory">*</span></label></td><td><textarea style="resize: none; overflow-y: hidden;vertical-align:middle;" class="input_field_medium" id="dueRemark"  cols="20" rows="2" name="dueRemark" value="" maxLength="256" onkeypress="return checkQuote();"></textarea></td>
						</tr>
						<%-- <%}%> --%>
						<tr id="btnsRow" style="display:none">
							<TH class="tblFooters" align="right" colSpan="5">
								<input type="hidden" id="authenticatedBy" name="authenticatedBy" value=""/>
								<input type="button" id="FinalPaymentAuthenticate" name="FinalPaymentAuthenticate" value="Authenticate"/>
								<!-- <input name="confirm" id="confirm" type="submit" value="Confirm Discharge" onClick="return conDischarge('confirmDischarge')">&nbsp; --> 
								<!-- confirmDischargeNew -->
								<input name="confirm" id="confirm" type="submit" value="Confirm Discharge" class="addPointerEvents" onClick="return conDischarge('confirmDischargeNew')">&nbsp;
								<input name="reset" type="submit" value="Reset" onclick="set('reset');"/>
							</TH>
						</tr>
						<tr>
							<input type="hidden" id="transactionId" name="transactionId" value="1061"/>
							<input type="hidden"  name="dispatch" id="dispatch"/>
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />	
						</tr>
					</table>
				</form>
				<script>
					<%if(request.getAttribute("totalAmount")!=null){%>
						document.getElementById('dueRow').style.display='table-row';
						//document.getElementById('authRow').style.display='table-row';
						document.getElementById('btnsRow').style.display='table-row';
					<%}%>
				</script>
			</div>
			<div id="patientCategory-content"></div>
		</div>
	</body>
</html>
