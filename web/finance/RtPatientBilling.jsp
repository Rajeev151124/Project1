<%@ page language="java" %>
<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<% Utility util = Utility.getInstance(); %>
	 <jsp:useBean id="payerbill" class="com.cgsl.neura.bean.PatientMainMenuVO" scope="page" /> 
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - Radiotherapy Patient Billing ::..</title>
		<script>
			function MM_openBrWindow1(theURL,winName,features) {
				var time=""; 
				time=document.getElementById('patientId').value;
				if(time!=""){
					targetWin = window.open(theURL+'?patient='+time,winName,features); 
					targetWin.focus();
				}
			}	
			function validation(){
				var pid=document.getElementById("patientId").value;
				var billno = document.getElementById('receiptNo').value;
				if(pid=="" && billno == ""){
					alert("Patient ID or Bill No. is required");
					document.getElementById("patientId").focus();
					return false;
				}
				return true;
			}
			
			function validationBillNo(){
				var billno = document.getElementById('receiptNo').value;
				if(billno == ""){
					alert("Bill No. is required");
					document.getElementById("receiptNo").focus();
					return false;
				}
				return true;
			}
			
			
			
			var value1="";
			function Validate(value){
				value1=value;
			}
			function set(target){
				document.insertForm.dispatch.value=target;		  
			}
			function displayErrorMessage(val){
				alert(val);
			}   
			$(document).ready(function(){
				
			$('#insertForm').validationEngine('hide');
			
			<%	if(request.getAttribute("serviceBreakUp")!=null && !request.getAttribute("serviceBreakUp").equals("")){ %>
		    MM_openBrWindow("Prints/"+'<%=request.getAttribute("serviceBreakUp").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
		    <% }  %>
			
		<%	if(request.getAttribute("CashBreakup")!=null && !request.getAttribute("CashBreakup").equals("")){ %>
		    MM_openBrWindow("Prints/"+'<%=request.getAttribute("CashBreakup").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
		    <% }  %>

			//var wind1=""; 
			});
		
			window.onload = function() {
		<%		 String msg="";
				if(request.getAttribute("Message")!=null){
					msg=request.getAttribute("Message").toString();
					if(!msg.equals("")){%>
						jQuery.blockUI({ 
						theme:     true, 
						title:    'RT PATIENT BILLING', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});  
		<%			}
				}	
				%>
			<%	String msg1="";
				if(request.getAttribute("Message1")!=null){  	
					msg1=request.getAttribute("Message1").toString();
				}
				if(!msg1.equals("")){ %>  
					displayErrorMessage('<%=msg1%>');  
		<%		}%> 
		<%		try{
					ArrayList bannerlist = null;
					if(request.getAttribute("Banner")!=null){
						String str = request.getAttribute("Banner").toString();
						javax.servlet.http.HttpSession sess = request.getSession(false);
						if(sess.getAttribute("BannerList")!=null){
							bannerlist =(ArrayList)sess.getAttribute("BannerList");
							if(str.equalsIgnoreCase("patientpayment")&& bannerlist.size()>0){ %>
							
	<%						}
						}
					}
				}catch (Exception ex) {
					ex.printStackTrace();
				} 
				int k=1;
				double billAmount=0.00;
				double dietAmount=0.00;
				double totalBillAmount=0.00;
				double minAmt=0.00;
				double dietminAmount=0.00;
				double totalminAmount=0.00;	
				double discount=0.00;
				double totaldiscount=0.00;
				double amtReceived=0.00;
				double amttotal=0.00;
				double balance=0.00;
				double refund=0.00;
				double creditAmt=0.00;
				double authAmt=0.00;
				String corrHouseNp	=	"";
				String corrStreetNo	=	"";
				String corrCityNo	=	"";
				String dischargeDateandTime="";
				String admitDateandTime="";
				if(request.getAttribute("FormBean")!=null){
					payerbill=(PatientMainMenuVO)request.getAttribute("FormBean");
					billAmount=payerbill.getBillAmount();
					dietAmount=payerbill.getDietbillAmount();
					totalBillAmount=(billAmount*1)+(dietAmount*1);
					if(payerbill.getTotalBillAmount()!=0){
						totalBillAmount=payerbill.getTotalBillAmount();
					}
					minAmt=payerbill.getMinAmt();
					dietminAmount=payerbill.getDietminAmt();
					totalminAmount=(minAmt*1)+(dietminAmount*1);	
					discount=payerbill.getDiscAmount();
					totaldiscount=totalBillAmount-discount;
					amtReceived=payerbill.getAmtReceived();
					if(payerbill.getAuthAmt()!=null){
						authAmt=payerbill.getAuthAmt();
						}
					if(payerbill.getLessRefund()!=0){
						creditAmt=payerbill.getLessRefund();
					}
					if(payerbill.getHouseno()!=null && !payerbill.getHouseno().equals("")){
						corrHouseNp		=	payerbill.getHouseno();
					}
					if(payerbill.getStreet()!=null && !payerbill.getStreet().equals("")){
						corrStreetNo	=	payerbill.getStreet();
					}
					if(payerbill.getCity()!=null && !payerbill.getCity().equals("")){
						corrCityNo		=	payerbill.getCity();
					}
					if(payerbill.getDischargeDate()!=null && !payerbill.getDischargeDate().equalsIgnoreCase("")){
						dischargeDateandTime=payerbill.getDischargeDate();
					}
					if(payerbill.getDischargeTime()!=null && !payerbill.getDischargeTime().equalsIgnoreCase("")){
						dischargeDateandTime=dischargeDateandTime;
					}
					if(payerbill.getAdmitDate()!=null && !payerbill.getAdmitDate().equalsIgnoreCase("")){
						admitDateandTime=payerbill.getAdmitDate();
					}
					if(payerbill.getAdmitTime()!=null && !payerbill.getAdmitTime().equalsIgnoreCase("")){
						admitDateandTime=admitDateandTime+" & "+payerbill.getAdmitTime();
					}
				}	
				int l=0;%>
			}
			function validateAlphaNumericCharacters(e){
				var validchars='abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890.';
				var keynum;
				var keychar;
				var numcheck;
				if(window.event){
					keynum=e.keyCode;
				}else if(e.which){
					keynum=e.which;
				}
				keychar=String.fromCharCode(keynum);
				if(validchars.indexOf(keychar)==-1){
					return false;
				}else{
					return true;
				}
			}
			function GetValueFromChild(val1,val2,val3,val4,val5,val6){
				document.getElementById('patientId').value=val1;
				document.getElementById('episodeId').value=val3;
				document.getElementById('patientId').focus(); 
			}
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			function displayErrorMessage(val){
				alert(val);
			}
			function assignValue(val1,val2){
				document.getElementById('customer').value=val1;
				document.getElementById('payerName').value=val2;
				set('displayCustomerBill');
			}
			/*function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}*/
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchRTDOpenEpisode",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 500
						});					
						},
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						document.getElementById("patientId").readOnly=true;
						$(" #episodeId ").val( ui.item.episode );
						document.getElementById("episodeId").readOnly=true;
						return false;
					},
					
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("episodeId").value='';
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+ "-" +item.episode+ "-" +item.openDate+ "</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
			function resetServiceValues(){
				document.getElementById("patientId").value='';
				document.getElementById("patientId").readOnly=false;
				document.getElementById("patientName").value='';
			}
			
			function printBill(servId)
			{ 
			var wind;
			wind = window.open("Prints/ServiceBreakup"+servId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				 wind.window.focus();
			}
			
			function printBillCash(cashId)
			{ 
			var wind1;
			wind1 = window.open("Prints/CashBreakup"+cashId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				 wind1.window.focus();
			}
			<%-- $(document).ready(function (){
				<%  if(request.getAttribute("patId")!=null && request.getAttribute("epId")!=null){ %>
						document.getElementById("patientId").value='<%=request.getAttribute("patId")%>';
						document.getElementById("episodeId").value='<%=request.getAttribute("epId")%>';
						document.insertForm.dispatch.value	=	'billsearch';
						$('#insertForm').trigger('submit');
						id="insertForm"
				<%}%>	
			}); --%>
		</script>
	</head>
	
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>RADIOTHERAPY PATIENT MAIN MENU</h3>    
				</div>
				 <FORM name="insertForm"  action="Rtpatientbill.do" method="post">
					<table width="100%" border="0">
						<tbody>
							<tr >
								<td width="9%" align=right>Patient ID<span class="mandatory">*</span>:</td>
								<td width="28%">
									<input type="text" id="patientId" maxlength="15"  name="patientId" value="<%=payerbill.getPatientId()%>"/> 
									<%if(payerbill.getPatientId().equalsIgnoreCase("")){%>
										<input type="button" name="clear" id="clear" value="Clear" onclick="resetServiceValues();"/>
									<%}%>
									<input type="submit" id="search" name="search" value="Search" onclick="set('billsearch');return validation()"/>
								</td>
								<td  align=right width="15%">Encounter ID:</td>
								<td  width="16%"><b><%=payerbill.getEpisodeId()%></b><input type="hidden" id="episodeId" readonly="readonly"  name="episodeId" value="<%=payerbill.getEpisodeId()%>"/></td>
								<td align=right width="10%">Bill No:</td>
								<td width="25%"><input type="text" id="receiptNo"  name="receiptNo" value="<%=payerbill.getReceiptNo()%>"/>
								<input type="submit" id="search" name="search" style="display:none;" value="Search" onclick="set('billNoSearch');return validationBillNo()"/>
								</td>
							</tr>
							<tr >
								<td align=right >Patient Name:</td>
								<td ><b><%=payerbill.getPatientName()%> </b>       
									<input type="hidden" id="patientName" readonly="readonly"  name="patientName" value="<%=payerbill.getPatientName()%>"/>
									<input type="hidden" id="payerGroupName" name="payerGroupName" value="<%=payerbill.getPayerGroupName()%>"/></td>
								<td align=right >Age:</td>
								<td ><b><%=payerbill.getAge()%></b><input type="hidden" id="age" readonly="readonly"  name="age" value="<%=payerbill.getAge()%>"/>     
									<input type="hidden" id="dateofBirth" name="dateofBirth"/></td>
								<td align=right >Gender:</td>
								<td ><b><%=payerbill.getGender()%></b><input type="hidden" id="gender" readonly="readonly"  name="gender" value="<%=payerbill.getGender()%>"/></td>
							</tr>
							<tr >
								<td align=right >Address:</td>
								<td  rowspan="3">
								
									<b><%=corrHouseNp+"\n"+corrStreetNo+"\n"+corrCityNo%></b>
									
								</td>
								<td align=right>Ref Doctor:</td>
								<td ><b><%=payerbill.getRefDoctor()%></b><input type="hidden" id="refDoctor" readonly="readonly"  name="refDoctor" value="<%=payerbill.getRefDoctor()%>"/></td>
								<td align=right >Ref Hosp:</td>
								<td ><b><%=payerbill.getRefHospital()%></b><input type="hidden" id="refHospital" readonly="readonly"  name="refHospital" value="<%=payerbill.getRefHospital()%>"/></td>
							</tr>
							<tr >
								<td></td>
								<td align=right>Admit Date & Time:</td>
								<td colspan="3"><b><%=admitDateandTime%></b></td>
							</tr>
							<tr >
								<td></td>
								<td align=right>Discharge Date & Time:</td>
								<td colspan="3"><b><%=dischargeDateandTime%></b></td>
							</tr>
							<tr >
								<td  align=right>Attending Dr:</td>
								<td><b><%=payerbill.getConsultingDr()%></b><input type="hidden" id="consultingDr" readonly="readonly"  name="consultingDr" value="<%=payerbill.getConsultingDr()%>"/></td>               
								<td  align=right>Payer Plan:</td>
							<% 	if(!(payerbill.getPatientId()).equalsIgnoreCase("") && payerbill.getPatientId()!=null){
									Hashtable ht= util.getTPAListpayer(payerbill.getPatientId(),payerbill.getEpisodeId());
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									String id=""; String desc="";
									int g=listOfIds.size();
									if(listOfIds!=null){			
										for(int i=0;i<listOfIds.size();i++){
											id = listOfIds.get(i).toString();
											desc = ht.get(id).toString();%>      				
									<td ><b><%=desc%></b></td> 	 
							<%			}
									} 
								} %>          
								<td  colspan="3"></td> 
							</tr>        
						</tbody>
					</table>    
					<TABLE class=data id="bill" width="100%"> 
						<THEAD>
							<TR>
								
								<td id=th1 colspan="4" align="left"><fieldset class="step">
									<legend>Bill Details</legend>
									</fieldset></td>
							</TR>
							<TR>
								<TH width="20%" id=th1 align="left" colspan=2>Particulars</TH>   
								<TH width="30%" id=th3 align="left">Total Amount</TH>                
							</TR>
						</THEAD>
						<TR >
							<TD colspan=2>Bill Amount</TD> 
							<TD><input id="totalBillAmount" style="direction:RTL;" readonly="readonly" name="totalBillAmount" type="text" size="10" value="<%=df.format(totalBillAmount)%>"/></TD> 
						</TR>
						<TR >
							<TD colspan=2>Less Discount</TD> 
							<TD><input id="discAmount" style="direction:RTL;" readonly="readonly" name="discAmount" type="text" size="10" value="<%=df.format(payerbill.getDiscAmount())%>"/></TD>
						</TR>
						<TR >
							<TD colspan=2>Min Amount</TD>
							<TD><input id="totalminAmount" style="direction:RTL;"readonly="readonly" name="totalminAmount" type="text" size="10" value="<%=df.format(totalminAmount)%>"/></TD>
						</TR>
					</table>
					<TABLE class=data id="bill" width="100%">  
					<%	 ArrayList al=null; 
						double total=0;int i=1;
						try{	
							if(request.getAttribute("payerbean")!=null){	
								al=(ArrayList)request.getAttribute("payerbean");
								if(al!=null){
									Iterator it=al.iterator();
									while(it.hasNext()){	
										PatientMainMenuVO pBean=(PatientMainMenuVO)it.next();
										total=total+pBean.getPayer1();
										String payer ="payer1"+i;
										String pname ="payerName"+i;
										String pgroup ="payerGroupName"+i;
										if(!pBean.getPayerGroupName().equalsIgnoreCase("Self") && !pBean.getPayerGroupName().equalsIgnoreCase("") ){%>
						<TR >
							<TD width="20%" align="left" colspan=2 ><%=pBean.getPayerName()%> Utilized Amount</TD>
							<TD width="30%" align="left"> 
								<input type="text" id="<%=payer%>" style="direction:RTL; readonly="readonly" name="<%=payer%>" size="10" value="<%=df.format(pBean.getPayer1())%>"/>
								<input type="hidden" id="<%=pname%>" readonly="readonly" name="<%=pname%>" size="10" value="<%=pBean.getPayerName()%>"/>
								<input type="hidden" id="<%=pgroup%>" readonly="readonly" name="<%=pgroup%>" size="10" value="<%=pBean.getPayerGroupName()%>"/>
							</TD> 
						</TR> 
				<%						}
										i++;
									}
								}
							}                    
						}catch(Exception e){e.printStackTrace();
						} %> 
						<TR >
				<% 		ArrayList list=null;  
						int j=1;
						try{		
							list=(ArrayList)request.getAttribute("payerplanIdlist");
							if(list!=null){
								Iterator it1=list.iterator();
								while(it1.hasNext()){	
									PatientMainMenuVO ppayer=(PatientMainMenuVO)it1.next();
									String pid ="payerplanid"+j;%>	
							<input type="hidden" id="<%=pid%>" readonly="readonly" name="<%=pid%>" size="10" value="<%=ppayer.getPayerplanid()%>"/>
				<%					j++;
								}
							}                    
						}catch(Exception e){e.printStackTrace();
						} %> 
						</TR> 
					</table>
						<input type="hidden" name="tablelength" value="<%=j%>"/>
					<TABLE class=data id="bill" width="100%">  
						<TR >
							<TD colspan=2 width="20%" align="left">Total Payer Utilized Amount</TD> 
							<TD width="30%" align="left"><input id="total" style="direction:RTL;" readonly="readonly" name="total" type="text" size="10" value="<%=df.format(total)%>"/></TD>
						</TR>   
						<TR >
							<TD colspan=2 width="20%" align="left">Less:Authorization/Advance Received</TD> 
							<TD><input id="amtReceived" style="direction:RTL;" readonly="readonly" name="amtReceived" type="text" size="10" value="<%=df.format(payerbill.getAmtReceived())%>"/></TD>
						</TR> 
						<%	amttotal=(total*1)+(amtReceived*1);
							refund=creditAmt;
							balance=totaldiscount-amttotal+creditAmt;%>
						<TR >
							<TD colspan=2>Refund Amount</TD>
							<TD><input id="lessRefund" style="direction:RTL;" readonly="readonly" name="lessRefund" type="text" size="10" value="<%=df.format(refund)%>"/></TD>
						</TR>
						<TR >
							<TD colspan=2>Balance Payable</TD>
							<TD><input id="balancePayable" style="direction:RTL;" readonly="readonly" name="balancePayable" type="text" size="10" value="<%=df.format(balance)%>"/></TD>
						</TR>
						<TR >
							<TD colspan=2>Authorized Amount</TD>
							<TD><input id="authAmt" style="direction:RTL;" readonly="readonly" name="authAmt" type="text" size="10" value="<%=df.format(authAmt)%>"/></TD>
						</TR>            
						<TR>
							<th class=tblFooters align=right colspan=3>
								<input type="submit" id="serviceBrkup" name="serviceBrkup" value="Service Breakup" onclick="set('ServiceBreakup');return validation()"/>
								<input type="submit" id="cashBrkup" name="cashBrkup" value="Cash Breakup" onclick="set('CashBreakup');return validation()"/>
								<input type="submit" name="Payment" value="Payment" onClick="set('paymentRedirect');" />
						<%	if(!payerbill.getReceiptNo().equals("")){%>
								<input type="submit" id="generateBill" name="generateBill" value="Generate Bill" onclick="set('billNoWiseGenerateBill');return validation()"/>
						<%	}else{	%>	
								<input type="submit" id="generateBill" name="generateBill" value="Generate Bill" onclick="set('generatebill');return validation()"/>
						<%	}%>
												
						<% 	ArrayList all=null; 
						try{		
							all=(ArrayList)request.getAttribute("payerbean");
							if(all!=null){
								Iterator it=all.iterator();
								while(it.hasNext()){	
									PatientMainMenuVO pBean1=(PatientMainMenuVO)it.next();
									if(!pBean1.getPayerName().equals("")){%>
									<input type="submit" id="cusName" id="cusName" value="<%=pBean1.getPayerName()%> Bill" onclick="assignValue('<%=pBean1.getCustmerId()%>','<%=pBean1.getPayerName()%>');"/>
							<%  }}
								}
					}   
						catch(Exception e){e.printStackTrace();
						} %> 
						<input type="submit" id="reset" name="reset" onclick="set('resetbill');" value="Reset"/>
						<input type="hidden" name="customer" id="customer" />
						<input type="hidden" name="payerName" id="payerName" />
						<input type="hidden" id="dispatch" name="dispatch"/>
							</TH>
						</TR>     
					</TABLE> 
				</form>			
			</div>	
		</div>
	</body>