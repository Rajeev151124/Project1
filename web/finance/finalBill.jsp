<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="payerbill" class="com.cgsl.neura.bean.PatientMainMenuVO" scope="page" />
<jsp:useBean id="status" class="com.cgsl.neura.bean.PatientMainMenuVO" scope="page" />
<jsp:useBean id="payerName" class="com.cgsl.neura.bean.PatientMainMenuVO" scope="page" />
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - FinalBill ::..</title>
		<script>
			function set(target){
				if(target=="displayReceiptWithoutLogo"){
					document.insertForm.logoStatus.value="withoutLogo";
					target="displayReceipt";
				}else if(target=="displayReceipt"){
					document.insertForm.logoStatus.value="";
				}
				document.insertForm.dispatch.value=target;
			}
			function checkrow1(x){
				document.getElementById('check').value=x;
			}
			function checkselect(){
				if(document.getElementById('check').value==""){
					alert("check the value");
					return false; 
				}else{
					return true; 
				}
			}
			function certify(){
				<% if(request.getAttribute("generatePdfPrint")!=null && !request.getAttribute("generatePdfPrint").equals("")){ %>
					MM_openBrWindow("Prints/"+'<%=request.getAttribute("generatePdfPrint").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				<% }if(request.getAttribute("detailedPdfPrint")!=null && !request.getAttribute("detailedPdfPrint").equals("")){%>
					MM_openBrWindow("Prints/"+'<%=request.getAttribute("detailedPdfPrint").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				<% } %>
			}
			
			function certifySelfContribution(){
				<% if(request.getAttribute("generatePdfPrintForPatCon")!=null && !request.getAttribute("generatePdfPrintForPatCon").equals("")){ %>
					MM_openBrWindowForSelfContribution("Prints/"+'<%=request.getAttribute("generatePdfPrintForPatCon").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				<% }  	%>
			} 
			
			function MM_openBrWindowForSelfContribution(theURL,winName,features) { //v2.0
				window.open(theURL,winName,features);
			}
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				window.open(theURL,winName,features);
			}
			$(document).ready(function () {
				<% if(request.getAttribute("detailedPdfPrint")!=null && !request.getAttribute("detailedPdfPrint").equals("")){ %>
						MM_openBrWindow("Prints/"+'<%=request.getAttribute("detailedPdfPrint").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				<%} if(request.getAttribute("generatePdfPrint")!=null && !request.getAttribute("generatePdfPrint").equals("")){ %>
						MM_openBrWindow("Prints/"+'<%=request.getAttribute("generatePdfPrint").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				<% 	}
				 if(request.getAttribute("generatePdfPrintForPatCon")!=null && !request.getAttribute("generatePdfPrintForPatCon").equals("")){ %>
						document.getElementById('selfCont').style.display='inline';
				<% 	}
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
					if(request.getAttribute("fStatus")!=null){
						status=(PatientMainMenuVO)request.getAttribute("fStatus");
					}
					if(request.getAttribute("payerName")!=null){
						payerName=(PatientMainMenuVO)request.getAttribute("payerName");
					} %> 
			});
		</script>
	</head>
	  
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
				<%  int status1=0;
					try{
						status1 = status.getStatus();
					}catch(Exception e){}
					if(status1==1){%>
						<h3>FINAL BILL</h3>
				<%  }
					if(status1==0){ %>
						<h3>INTERIM BILL</h3>
				<% 	}%>
				</div>
				<FORM name="insertForm" action="finalbill.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td>
								<table width="100%" border="0">
									<tbody>
										<tr >
											<td width="9%" align=right>Patient Id:</td>
											<td width="20%" ><b><%=payerbill.getPatientId()%></b>
												<input type="hidden" id="status" readonly="readonly" size="15" maxlength="14" name="status" value="<%=status.getStatus()%>"/> 
												<input type="hidden" id="patientId" readonly="readonly" maxlength="14" size="15" name="patientId" value="<%=payerbill.getPatientId()%>"/> 
												<input id="check" readonly="readonly" name="check" type="hidden" size="10" value=""/>
											</td>
											<td width="15%" align=right>Encounter Id:</td>
											<td width="23%" ><b><%=payerbill.getEpisodeId()%></b><input type="hidden" readonly="readonly" id="episodeId"  size="15" name="episodeId" value="<%=payerbill.getEpisodeId()%>"/></td>
											<td align=right width="15%">BillNO:</td>
											<td width="23%"><b><%=payerbill.getReceiptNo()%></b><input type="hidden" id="receiptNo" readonly="readonly" size="15" name="receiptNo" value="<%=payerbill.getReceiptNo()%>"/>     
											</td>
										</tr>
										<tr >
											<td align=right >Patient Name:</td>
											<td ><b><%=payerbill.getPatientName()%> </b>       
												<input type="hidden" id="patientName" readonly="readonly" size="25" name="patientName" value="<%=payerbill.getPatientName()%>"/>           
												<input type="hidden" id="payerGroupName" name="payerGroupName" value="<%=payerName.getPayerGroupName()%>"/>
											</td>
											<td align=right >Age:</td>
											<td ><b><%=payerbill.getAge()%></b><input type="hidden" id="age" readonly="readonly" size="15" name="age" value="<%=payerbill.getAge()%>"/>
												<input type="hidden" id="dateofBirth" name="dateofBirth"/></td>
											<td align=right >Gender:</td>
											<td ><b><%=payerbill.getGender()%></b><input type="hidden" id="gender" readonly="readonly" size="15" name="gender" value="<%=payerbill.getGender()%>"/></td>
										</tr>
										<tr >
											<td align=right >Address:</td>
 											<td  rowspan="3">
												<b><%=corrHouseNp+"\n"+corrStreetNo+"\n"+corrCityNo%></b>
											</td>
											<td align=right >Ref Doctor:</td>
											<td ><b><%=payerbill.getRefDoctor()%></b><input type="hidden" id="refDoctor" readonly="readonly" size="15" name="refDoctor" value="<%=payerbill.getRefDoctor()%>"/></td>
											<td align=right >Ref Hosp:</td>
											<td ><b><%=payerbill.getRefHospital()%></b><input type="hidden" id="refHospital" readonly="readonly" size="15" name="refHospital" value="<%=payerbill.getRefHospital()%>"/></td>
										</tr>
										<tr >
											<td></td>
											<td align=right >Admit Date & Time:</td>
											<td colspan="3"><b><%=admitDateandTime%></b></td></tr>
											<tr >
											<td></td>
											<td align=right>Discharge Date & Time:</td>
											<td colspan="3"><b><%=dischargeDateandTime%></b></td>
										</tr>
										<tr >
											<td  align=right>Attending Dr:</td>
											<td><b><%=payerbill.getConsultingDr()%></b><input type="hidden" id="consultingDr" readonly="readonly" size="25" name="consultingDr" value="<%=payerbill.getConsultingDr()%>"/></td>               
											<td align=right >PayerPlan:</td>
 										<%-- <% 	if(!(payerbill.getPatientId()).equalsIgnoreCase("") && payerbill.getPatientId()!=null){
												Hashtable ht= util.getTPAListpayer(payerbill.getPatientId(),payerbill.getEpisodeId());
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												String id=""; String desc="";
												int g=listOfIds.size();
												if(listOfIds!=null){			
													for(int i=0;i<listOfIds.size();i++){
														id = listOfIds.get(i).toString();
														desc = ht.get(id).toString();%>      				
											<td width="10%"><b><%=desc%></b></td> 	 
										<%			}
												} 
											} %>         --%>
											<td width="10%"><b><%=payerName.getPayerName()%></b></td> 	 
											<td  colspan="2"></td> 
										</tr>
										<tr class=even>
										</tr>
									</tbody>
								</table>
							</td>	
						</tr>
					</table>  
					<TABLE class=data id="bill" width="100%"> 
						<THEAD>
							<TR>
								<td colspan="5" align="left">										
									<fieldset class="step">
									<legend>Payment Details View</legend>
									</fieldset>
								</td>
							</TR>
							<TR>
								<TH width="40%" id=th1 align="left">Particulars</TH>
			<%					if(!payerName.getPayerGroupName().equalsIgnoreCase("Self") && !payerName.getPayerGroupName().equalsIgnoreCase("")) {%>
								<TH width="19%" id=th3>PayerAmount</TH> 
								<TH width="19%" id=th3>PatientAmount</TH>    
			<%  				} else{%>
								<TH width="40%" id=th3 align="left">TotalAmount</TH> 
			<% 					}%>    
							</TR>
						</THEAD>
			<%			if(!payerName.getPayerGroupName().equalsIgnoreCase("Self") && !payerName.getPayerGroupName().equalsIgnoreCase("")){
							try{
								ArrayList al=new ArrayList();  
								al=(ArrayList)request.getAttribute("serviceslist");
								if(al!=null){
									Iterator it=al.iterator();
									while(it.hasNext()){	
										PatientMainMenuVO pmain=(PatientMainMenuVO)it.next();%>
						<TR >
							<TH ><input type="checkbox" style="display:none;" name="accomodationCharges" id="accomodationCharges" checked value="<%=payerbill.getPatientId()%>,<%=payerbill.getEpisodeId()%>,<%=pmain.getServiceGroupId()%>" onclick="checkrow1('<%=pmain.getServiceGroupId()%>');" /><%=pmain.getServiceGroup()%></TH> 
							<TD><input id="accomodationPatient" readonly="readonly" name="accomodationPatient" type="text" size="10" value="<%=df.format(pmain.getPayerContribution())%>"/></TD>
							<TD><input id="accomodationTotal" readonly="readonly" name="accomodationTotal" type="text" size="10" value="<%=df.format(pmain.getPatientContribution())%>"/></TD>
						</TR>
			<% 						}
								}                               
							}catch(Exception e1){
							}
						}else{
							try{
								ArrayList al1=new ArrayList();  
								al1=(ArrayList)request.getAttribute("serviceslist");
								if(al1!=null){
									Iterator it1=al1.iterator();
									while(it1.hasNext()){	
										PatientMainMenuVO pmain1=(PatientMainMenuVO)it1.next();
										//double totalamount=pmain1.getSelfPayerAmount()*pmain1.getQuantity();		
										%>
								<TR >
									<TH ><input type="checkbox" style="display:none;" name="accomodationCharges" id="accomodationCharges" checked value="<%=payerbill.getPatientId()%>,<%=payerbill.getEpisodeId()%>,<%=pmain1.getServiceGroupId()%>" onclick="checkrow1('<%=pmain1.getServiceGroupId()%>');" /><%=pmain1.getServiceGroup()%></TH> 
									<TD><input id="selfPayerAmount" readonly="readonly" name="selfPayerAmount" type="text" size="10" value="<%=df.format(pmain1.getSelfPayerAmount())%>"/></TD>
								</TR>
			<%						}
								}                               
							}catch(Exception e1){
							}
						}%> 
					</table>			
					<TABLE class=data id="bill" width="100%"> 
						<THEAD>
							<TR>
								<td colspan="4" align="left">										
										<fieldset class="step">
										<legend>Bill Details</legend>
										</fieldset>
										</td>
							</TR>
							<TR>
								<TH width="50%" id=th1 align="left">Particulars</TH>   
								<TH width="50%" id=th3 align="left">TotalAmount</TH>                
							</TR>
						</THEAD>
						<TR >
			
							<TD width="50%">Bill Amount</TD> 
							<TD width="50%"><input id="billAmount" readonly="readonly" name="billAmount" type="text" size="10" value="<%=df.format(totalBillAmount)%>"/></TD> 
						</TR>
						<TR >
							<TD width="50%">Less Discount</TD> 
							<TD width="50%"><input id="discAmount" readonly="readonly" name="discAmount" type="text" size="10" value="<%=df.format(payerbill.getDiscAmount())%>"/></TD>
						</TR>
						<TR >
							<TD width="50%">Min Amount</TD>
							<TD width="50%"><input id="minAmt" readonly="readonly" name="minAmt" type="text" size="10" value="<%=df.format(totalBillAmount)%>"/></TD>
						</TR>
					</table>
					<TABLE class=data id="bill" width="100%">  
			<% 		ArrayList al=null; 
					double total=0;int i=1;
					try{		
						al=(ArrayList)request.getAttribute("payerbean");
						if(al!=null){
							Iterator it=al.iterator();
							while(it.hasNext()){	
								PatientMainMenuVO pBean=(PatientMainMenuVO)it.next();
								total=total+pBean.getPayer1();
								String payer ="payer1"+i;
								String pid ="payerplanid"+i;
								String pname ="payerName"+i;	   
								if(!pBean.getPayerGroupName().equalsIgnoreCase("Self") && !payerName.getPayerGroupName().equalsIgnoreCase("")){%>
		 
						<TR >
							<TD width="50%"><%=pBean.getPayerName()%> Utilized Amount</TD>
							<TD width="50%"> 
								<input type="text" id="<%=payer%>" readonly="readonly" name="<%=payer%>" size="10" value="<%=df.format(pBean.getPayer1())%>"/>
								<input type="hidden" id="<%=pid%>" readonly="readonly" name="<%=pid%>" size="10" value="<%=pBean.getPayerplanid()%>"/>
								<input type="hidden" id="<%=pname%>" readonly="readonly" name="<%=pname%>" size="10" value="<%=pBean.getPayerName()%>"/></TD>
						</TR> 
			<% 					}
								i++;
							}
						}                    
					}catch(Exception e1){
					}%> 
					</table>
					<input type="hidden" name="tablelength" value="<%=i%>"/>
					<TABLE class=data id="bill" width="100%">  
						<TR >
							<TD width="50%">Total Payer Utilized Amount</TD> 
							<TD width="50%"><input id="total" readonly="readonly" name="total" type="text" size="10" value="<%=df.format(total)%>"/></TD>
						</TR>   
						<TR >
							<TD width="50%">Less:Authorisation/Advance Received</TD> 
							<TD width="50%"><input id="amtReceived" readonly="readonly" name="amtReceived" type="text" size="10" value="<%=df.format(payerbill.getAmtReceived())%>"/></TD>
						</TR> 
			<%		amtReceived=payerbill.getAmtReceived();
					amttotal=(total*1)+(amtReceived*1);
					refund=creditAmt;
					balance=totaldiscount-amttotal+creditAmt;%>
						<TR >
							<TD width="50%">Refund</TD>
							<TD width="50%"><input id="lessRefund" readonly="readonly" name="lessRefund" type="text" size="10" value="<%=df.format(refund)%>"/></TD>
						</TR>
						<TR >
							<TD width="50%">Balance Payable</TD>
							<TD width="50%"><input id="balancePayable" readonly="readonly" name="balancePayable" type="text" size="10" value="<%=df.format(balance)%>"/></TD>
						</TR>           
						<TR>
							<TH height="22" colSpan=7 align=right class=tblFooters> 
								<!-- <input type="submit" name="Payment" value="Payment" onClick="set('paymentRedirect');"/> --> 	   
								<input type="submit" id="detailBill" name="detailBill" value="DetailBill PDF" onclick="set('displayReceipt');"/>
								<input type="submit" id="detailBillWithoutLogo" name="detailBillWithoutLogo" value="DetailBill W/O Logo" onclick="set('displayReceiptWithoutLogo');"/>
								<input type="submit" id="detailBillInExcell" name="detailBillInExcell" value="DetailedBill In Excel" onclick="set('displayReceiptInExcell');"/>
								<!-- added button for breakUp bill for BIACH 
								<input type="submit" id="breakUp" name="breakUp" value="Credit-BreakUp-Bill" onclick="set('creditBreakUpBill');"/> -->
								<!--  added button for cash-breakUp 
								<input type="submit" id="cashBreakUp" name="cashBreakUp" value="Cash-BreakUp-Bill" onclick="set('cashBreakUp');"/>-->
								<input type="button" id="back" name="back" value="Back" onclick="history.back();"/>
								<input name="print" type="button" value="Print" id="print" onclick="certify();" />
								<input type="button" name="selfCont" value="Self Contribution" id="selfCont" style="display:none;" onclick="certifySelfContribution();" />        
								<input type="submit" id="reset" name="reset" value="Reset" onclick="set('resetbill');"/>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="logoStatus" id="logoStatus" />
							</TH>
						</TR>     
					</TABLE>  
				</form>	
			</div>	
		</div>
	</body>