<%@ page language="java" %>
<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<% Utility util = Utility.getInstance(); %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<jsp:useBean id="payerbill" class="com.cgsl.neura.bean.PatientMainMenuVO" scope="page" />
<jsp:useBean id="payerBean" class="com.cgsl.neura.bean.PatientMainMenuVO" scope="page" />
<jsp:useBean id="status" class="com.cgsl.neura.bean.PatientMainMenuVO" scope="page" />
<jsp:useBean id="payerName" class="com.cgsl.neura.bean.PatientMainMenuVO" scope="page" />
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - FinalReceipt ::..</title>
		<script src="js/aw.js" type="text/javascript"></script>
		<link href="css/aw.css" rel="stylesheet">
		<script>
			function MM_openBrWindow1(theURL,winName,features) {
				var time=""; 
				time=document.getElementById('patientId').value;
				if(time!=""){
					window.open(theURL+'?patient='+time,winName,features); 
				}
			}
			function set(target){
				document.insertForm.dispatch.value=target;
			}
			function displaySubmissionBill(){
				<% if(request.getAttribute("payerSubmissionPdfPrint")!=null && !request.getAttribute("payerSubmissionPdfPrint").equals("")){ %>
					MM_openBrWindowForSubmission("Prints/"+'<%=request.getAttribute("payerSubmissionPdfPrint").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				<% }  	%>
			}
			function displayPharmacySubmissionBill(){
				<% if(request.getAttribute("payerPharmacySubmissionPdfPrint")!=null && !request.getAttribute("payerPharmacySubmissionPdfPrint").equals("")){ %>
					MM_openBrWindowForSubmission("Prints/"+'<%=request.getAttribute("payerPharmacySubmissionPdfPrint").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				<% }  	%>
			}
			function certify(){
				<% 	if(request.getAttribute("detailedPdfPrint")!=null && !request.getAttribute("detailedPdfPrint").equals("")){ %>
						MM_openBrWindow("Prints/"+'<%=request.getAttribute("detailedPdfPrint").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				<% 	}
					if(request.getAttribute("dischargeBillPdf")!=null && !request.getAttribute("dischargeBillPdf").equals("")){ %>
						MM_openBrWindow("Prints/"+'<%=request.getAttribute("dischargeBillPdf").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			    <% 	}
					if(request.getAttribute("dischargeBreakUpBillPdf")!=null && !request.getAttribute("dischargeBreakUpBillPdf").equals("")){ %>
						MM_openBrWindow("Prints/"+'<%=request.getAttribute("dischargeBreakUpBillPdf").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			    <% 	} %>
				/*var queryString = "";
				var pid= document.getElementById("patientId").value;
				queryString = queryString + "patientId="+pid+"&"; 
				var eid=document.getElementById("episodeId").value; 
				queryString = queryString + "episodeId="+eid+"&";
				var pname=document.getElementById("patientName").value; 
				queryString = queryString + "patientName="+pname+"&";
				var age=document.getElementById("age").value; 
				queryString = queryString + "age="+age+"&";
				var gender=document.getElementById("gender").value; 
				queryString = queryString + "gender="+gender+"&";
				var status=document.getElementById("status").value; 
				queryString = queryString + "status="+status+"&";
				var receiptNo=document.getElementById("receiptNo").value; 
				queryString = queryString + "receiptNo="+receiptNo+"&";
				MM_openBrWindow('inPatientfinalReceipt.jsp?'+queryString,'','width=750,height=900');*/
			} 
			function MM_openBrWindow(theURL,winName,features) { 
				window.open(theURL,winName,features);
			}
			function MM_openBrWindowForSubmission(theURL,winName,features) { 
				window.open(theURL,winName,features);
			}
			window.onload = function() {
			<% 	if(request.getAttribute("buttonName")!=null && !request.getAttribute("buttonName").equals("") && request.getAttribute("buttonName").equals("payerPrint")){%>
					displaySubmissionBill();
			<%	}else{
					if(request.getAttribute("detailedPdfPrint")!=null && !request.getAttribute("detailedPdfPrint").equals("")){ %>
						MM_openBrWindow("Prints/"+'<%=request.getAttribute("detailedPdfPrint").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				<% }if(request.getAttribute("payerPharmacySubmissionPdfPrint")!=null && !request.getAttribute("payerPharmacySubmissionPdfPrint").equals("")){ %>
						document.getElementById('pharmacyPrint').style.display='inline';
				<% 	}if(request.getAttribute("dischargeBillPdf")!=null && !request.getAttribute("dischargeBillPdf").equals("")){ %>
						MM_openBrWindow("Prints/"+'<%=request.getAttribute("dischargeBillPdf").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				<% 	}if(request.getAttribute("dischargeBreakUpBillPdf")!=null && !request.getAttribute("dischargeBreakUpBillPdf").equals("")){ %>
						MM_openBrWindow("Prints/"+'<%=request.getAttribute("dischargeBreakUpBillPdf").toString()%>'+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				<% 	}
				} 
				String corrHouseNp	=	"";
				String corrStreetNo	=	"";
				String corrCityNo	=	"";
				String dischargeDateandTime="";
				String admitDateandTime="";
				if(request.getAttribute("FormBean")!=null){
					payerbill=(PatientMainMenuVO)request.getAttribute("FormBean");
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
						dischargeDateandTime=dischargeDateandTime+" & "+payerbill.getDischargeTime();
					}
					if(payerbill.getAdmitDate()!=null && !payerbill.getAdmitDate().equalsIgnoreCase("")){
						admitDateandTime=payerbill.getAdmitDate();
					}
					if(payerbill.getAdmitTime()!=null && !payerbill.getAdmitTime().equalsIgnoreCase("")){
						admitDateandTime=admitDateandTime+" & "+payerbill.getAdmitTime();
					}
					if(payerbill.getPayerGroupName()!=null && !payerbill.getPayerGroupName().equalsIgnoreCase("") && !payerbill.getPayerGroupName().equalsIgnoreCase("SELF")){%>
						document.getElementById('payerPrint').style.display='inline';
			<%		}
				}
				if(request.getAttribute("fStatus")!=null){
					status=(PatientMainMenuVO)request.getAttribute("fStatus");
				}
				if(request.getAttribute("payerName")!=null){
					payerName=(PatientMainMenuVO)request.getAttribute("payerName");
				} %>
			}
			function backToInPatientBill(){
				var patId = '<%=payerbill.getPatientId()%>';
				var epId = '<%=payerbill.getEpisodeId()%>';
				window.location.href = "inpatientbill.do?dispatch=billsearch&patientId="+patId+"&episodeId="+epId;
			}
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
						<h3>DETAIL BILL</h3>
				<% 	}%>
				</div>
				<FORM name="insertForm" action="finalbill.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td>
								<table width="100%">
									<tbody>
										<tr >
											<td width="9%" align=right>Patient ID:</td>
											<td width="20%" ><b><%=payerbill.getPatientId()%></b>
												<input type="hidden" id="status" readonly="readonly" size="15" maxlength="14" name="status" value="<%=status.getStatus()%>"/> 
												<input type="hidden" id="patientId" readonly="readonly" size="15" maxlength="14" name="patientId" value="<%=payerbill.getPatientId()%>"/> 
											</td>	
											<td width="15%" align=right>Encounter ID:</td>
											<td width="23%" ><b><%=payerbill.getEpisodeId()%></b><input type="hidden" readonly="readonly" id="episodeId" size="15" name="episodeId" value="<%=payerbill.getEpisodeId()%>"/></td>
											<td align=right width="15%">BillNO</td>
											<td width="23%"><b><%=payerbill.getReceiptNo()%></b><input type="hidden" id="receiptNo" readonly="readonly" size="15" name="receiptNo" value="<%=payerbill.getReceiptNo()%>"/>     
											</td>
										</tr>
										<tr >
											<td align=right >Patient Name:</td>
											<td ><b><%=payerbill.getPatientName()%> </b>       
												<input type="hidden" id="patientName" readonly="readonly" size="25" name="patientName" value="<%=payerbill.getPatientName()%>"/> 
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
											<td align=right >Discharge Date & Time:</td>
											<td colspan="3"><b><%=dischargeDateandTime%></b></td>
										</tr>
										<tr >
											<td  height="27" align=right>Attending Dr:</td>
											<td><b><%=payerbill.getConsultingDr()%></b><input type="hidden" id="consultingDr" readonly="readonly" size="25" name="consultingDr" value="<%=payerbill.getConsultingDr()%>" /></td>
											<td align=right >PayerPlan:</td>
								<%--	<% 	if(!(payerbill.getPatientId()).equalsIgnoreCase("") && payerbill.getPatientId()!=null){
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
											} %>     --%>	
											<td width="10%"><b><%=payerName.getPayerName()%></b></td>      
											<td  colspan="2"></td> 
										</tr>
										<tr class=even>
										</tr>
									</tbody>
								</table>
							</td>	
						</tr>
					</TABLE>
					<TABLE class=data id="bill" width="100%"> 
						<THEAD>
							<TR>
								<td colspan="5" align="left">										
									<fieldset class="step">
									<legend>Bill Details</legend>
									</fieldset>
								</td>
							</TR>
							<TR class="hder">
						<%	if(!payerName.getPayerGroupName().equalsIgnoreCase("Self") && !payerName.getPayerGroupName().equalsIgnoreCase("")){%>
								<TH width="40%" id=th1>Particulars</TH>   
								<TH width="10%" id=th3>Date</TH>
								<TH width="10%" id=th3>Qty</TH>
								<TH width="20%" id=th3>payerContribution</TH>   
								<TH width="20%" id=th3>patientContribution</TH> 
						<% 	} else{%>
								<TH width="40%" id=th1>Particulars</TH>   
								<TH width="10%" id=th3>Date</TH>
								<TH width="10%" id=th3>Qty</TH>
								<TH width="20%" id=th3>Amount</TH> 
								<TH width="20%" id=th3>TotalAmount</TH>    
						<% 	}%>    
							</TR>
						</THEAD>
					   <%   try{ 
								ArrayList al=null; 
								ArrayList list=new ArrayList();
								PatientMainMenuVO mvo=new PatientMainMenuVO();
								int s = 0;
								if(request.getAttribute("checklength") != null)
									s=new Integer(request.getAttribute("checklength").toString());
								for(int i=0;i<s;i++){
									al=(ArrayList)request.getAttribute("PayerList"+i);
									if(al!=null){
										Iterator it=al.iterator();
										while(it.hasNext()){	
											PatientMainMenuVO main=(PatientMainMenuVO)it.next();%>
						<TR >	
						<%					if(!main.getServiceGroup().equalsIgnoreCase(mvo.getServiceGroup())){%>
							<TH colspan="5"><%=main.getServiceGroup()%></TH>   
						<%					}%> 
						</TR>	
						<TR >
						<%					if(!payerName.getPayerGroupName().equalsIgnoreCase("Self") && !payerName.getPayerGroupName().equalsIgnoreCase("")){%>
							<TH><%=main.getSerName()%></TH>    
							<TD><%=main.getDate()%></TD> 
							<TD><%=main.getQuantity()%></TD>
							<TD><%=df.format(main.getPayerContribution())%></TD>
							<TD><%=df.format(main.getPatientContribution())%></TD>
						<%  				} else{
												double totalamount=main.getQuantity()*main.getSelfPayerAmount();%>
							<TH><%=main.getSerName()%></TH>    
							<TD><%=main.getDate()%></TD> 
							<TD><%=main.getQuantity()%></TD>
							<TD><%=df.format(main.getSelfPayerAmount())%></TD>
							<TD><%=df.format(totalamount)%></TD>
						<% }%>   
						</TR>
						<% 						 mvo.setServiceGroup(main.getServiceGroup());
												list.add(mvo);
										}
									} 
								}                               
							}catch(Exception e1){System.out.println("Exception"+ e1);
							}%> 
						<TR>
							<TH height="22" colSpan=7 align=right class=tblFooters>   
								<input type="button" id="back" name="back" Value="Back" onclick="backToInPatientBill();"/>
								<input name="print" type="button" value="Print" id="print" onclick="certify();" /> 
								<input name="payerPrint" type="button" value="Payer Print" id="payerPrint" style="display:none;" onclick="displaySubmissionBill();" /> 
								<input name="pharmacyPrint" type="button" value="Pharmacy Print" id="pharmacyPrint" style="display:none;" onclick="displayPharmacySubmissionBill();" />								
								<input type="hidden" name="dispatch" id="dispatch">
							</TH>
						</TR>   
					</TABLE> 
				</form>
			</div>
		</div>	
	</body>