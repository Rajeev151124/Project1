<%@page import="com.cgsl.neura.bean.PatientPaymentApportionmentTbl"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.Iterator" %>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="com.cgsl.neura.bean.PaymentDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" %>


<% Utility util = Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PaymentDetailsTbl" scope="page" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - Out Patient Receipt ::..</title>
		<script>
			function certify(){
				<%if(request.getAttribute("printDoctorPrescription")!=null){
					String id2 = request.getAttribute("printDoctorPrescription").toString(); %>
					printDoctorFile('<%=id2%>');
				<%	}  %>
				<%  		if(request.getAttribute("Updatedprint")!=null){
					String id2 = request.getAttribute("Updatedprint").toString(); %>
					printFile1('<%=id2%>');
		<%		}%>
				
				
			}	
			function withoutLogoPrint(){
					<%if(session.getAttribute("Updatedprint")!=null){
						String id = session.getAttribute("Updatedprint").toString(); %>
						printWithoutLogoFile('<%=id%>');
				<%	}  %>
			}		
						
			function set(target){
				document.outpatientbill.dispatch.value=target;
			}
			function MM_openBrWindow(theURL,winName,features) { 
				window.open(theURL,winName,features);
			}
			function makeArray0() {
				for (i = 0; i<makeArray0.arguments.length; i++)
				this[i] = makeArray0.arguments[i];
			}
			var numbers = new makeArray0('','one','two','three','four','five','six','seven','eight','nine','ten','eleven','twelve','thirteen','fourteen','fifthteen','sixteen','seventeen','eighteen','nineteen');
			var numbers10 = new makeArray0('','ten','twenty','thirty','fourty','fifty','sixty','seventy','eighty','ninety');

			function chequeAmount(input) {
				var rupees = Math.floor(input);
				var paise = Math.round((input*100 - rupees*100));
				var thousands = (rupees - rupees % 1000) / 1000;
				var lakhs = 0;
				var crores = 0;
				rupees -= thousands * 1000;
				if(thousands > 99) {
					lakhs = Math.floor(thousands / 100) ;
					thousands = thousands - lakhs*100;
				}	
				if(lakhs > 99) {
					crores = Math.floor(lakhs / 100) ;
					lakhs = lakhs - crores*100;
				}
				if(crores > 99) {
					alert ("Amount Too Long");
					return '';
				}
				var hundreds = (rupees - rupees % 100) / 100;
				rupees -= hundreds * 100;
				var output = '';
				output += (crores > 0 ? fN(crores) + ' Crores ' : '') +
					((( lakhs >0 || thousands > 0 ||
					hundreds > 0 || rupees > 0 ||
					paise > 0
					) && crores > 0) ? 'and ' : '') +
					(lakhs > 0 ? fN(lakhs) + ' Lakhs ' : '') +
					(thousands > 0 ? fN(thousands) + ' thousand ' : '') +
					(hundreds > 0 ? fN(hundreds) + ' hundred ' : '') +
					(rupees > 0 ? fN(rupees) + ' ' : '') +
					((lakhs >0 || thousands > 0 || hundreds > 0 || rupees > 0) ? 'rupees ' : '') +
					((Math.floor(input) > 0 && paise > 0) ? 'and ' : '') +
					(paise > 0 ? fN(paise) + ' paise' : '');
				return output.substring(0,1).toUpperCase() + output.substring(1);
			}
			function fN(i) {
				if (i<20) return numbers[i];
					var tens = (i - i % 10) / 10, units = i - (i - i % 10);
					return numbers10[tens] + ((tens > 0 && units > 0) ? '-' : '') + numbers[units];
			}
			window.onload = function() {
				closeWin();
		<%  	if(request.getAttribute("FormBean")!=null){
					form =(PaymentDetailsTbl)request.getAttribute("FormBean");
				}    
				String bno = "";
				if(request.getAttribute("form")!=null){
					form =(PaymentDetailsTbl)request.getAttribute("form");
				}	 
				bno = form.getReceiptId();
				
				String pid = form.getPatientDetailsTbl().getPatientId();
				String eid = form.getEpisodeDetailsTbl().getEpisodeId();
				if(request.getAttribute("PrintrefundId")!=null){
					String id = request.getAttribute("PrintrefundId").toString(); %>
					printFile('<%=id%>');
		<% 		}  %>
			}
			function validateIntegerFields(e){
				var keynum;
				var keychar;
				var numcheck;
				if(window.event){
					keynum=e.keyCode;
				}else if(e.which){
					keynum=e.which;
				}
				keychar=String.fromCharCode(keynum);
				numcheck=/\d/;
				return numcheck.test(keychar);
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
				}else {
					return true;
				}
			}			
			var wind=""; 
			function printFile(receiptId){
				window.open("Prints/Receipt"+receiptId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			}
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			function printFile1(recId){
				window.open("Prints/"+recId+".pdf","_blank","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				window.focus();
			}
			function printWithoutLogoFile(recId){
				window.open("Prints/PaymentwithoutLogo"+recId+".pdf","Report2","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				window.focus();
			}
			function printDoctorFile(recId){				
				var r = confirm ("Do You Want Doctor Prescription Form");
				if (r == true) {
					 window.open("Prints/"+recId+".pdf","_blank","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					window.focus();
					<%if(session.getAttribute("Updatedprint")!=null){
					String id = session.getAttribute("Updatedprint").toString(); %>
						printFile1('<%=id%>');
				   <%	}  %>
				}else{
					return false;
				}
			}
			function printFile2(recId){
				var r = confirm("Please Click OK to get Departmentwise prints");
				if (r == true) {
					window.open("Prints/Reuisition"+recId+".pdf","Report2","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				}
			}
			$(document).ready(function(){
		<%  		if(request.getAttribute("printDoctorPrescriptionUpdated")!=null){
					String id2 = request.getAttribute("printDoctorPrescriptionUpdated").toString(); %>
					printDoctorFile('<%=id2%>');
		<%		}%>
		<%  		if(request.getAttribute("Updatedprint")!=null){
			String id2 = request.getAttribute("Updatedprint").toString(); %>
			printFile1('<%=id2%>');
<%		}%>
		<% if(session.getAttribute("RequisitionPrint")!=null && !session.getAttribute("RequisitionPrint").equals("")){
					String requiId	=	session.getAttribute("RequisitionPrint").toString();%>
					printFile2('<%=requiId%>');
		<%		}%>				
			});
		</script>
	</head>	
	<body>
		<div id="content">            
        <div id="wrapper">
		<div style="" id="titletxt">
            <h3>Out Patient Bill cum Receipt</h3>    
        </div>
			<FORM name="outpatientpay" action="outpatientpay.do" method=post>
				<table width="90%" border="0">
					<tr>
						<td colspan="2"><table width="100%">
							<tbody>
								<tr >
									<td width="18%" height="33"  align=left>Patient ID</td>
									<td width="25%" >
										<input type="text" id="patientId" maxlength="14" size="20" readonly="readonly" name="patientId" value="<%=form.getPatientDetailsTbl().getPatientId()%>"  onkeypress="return validateAlphaNumericCharacters(event)"/>
									</td>
									<td width="12%" align=left>Episode ID</td>
									<td width="18%" ><input type="text" id="episodeId" readonly="readonly" size="20" name="episodeId" value="<%=form.getEpisodeDetailsTbl().getEpisodeId()%>"/></td>
									<td width="13%" align=left>Bill No.</td>
									<td width="14%" ><input type="text" id="receiptNo" readonly="readonly" size="20" name="receiptNo" value="<%=bno%>"/></td>
								</tr>
								<tr >
									<td width="18%" height="34" align=left>Patient Name </td>
									<td width="25%"><input type="text" id="patientName" readonly="readonly" size="20" name="patientName" value="<%=form.getPatientName()%>"/></td>
									<td align=left width="12%">Age</td>
									<td width="18%"><input type="text" id="age" readonly="readonly" size="20" name="age" value="<%=form.getAge()%>"/>
										<input type="hidden" id="dateofBirth" name="dateofBirth"/></td>
									<td align=left width="13%">Gender</td>
									<td width="14%"><input type="text" id="gender" readonly="readonly"size="20" name="gender"  value="<%=form.getGender()%>"/></td>
								</tr>
								<tr >
									<td width="18%" height="37" align=left>Consulting Dr </td>
									<td width="25%" colspan=5><input type="text" id="consultingDr" readonly="readonly" size="25" name="consultingDr" value="<%=form.getConsultingDr()%>"/></td>
									<input type="hidden" id="lessDiscount" name="lessDiscount" value="<%=form.getTotalDiscount()%>"/>
									<input type="hidden" id="amount" name="amount" value="<%=form.getAmount()%>"/>
								</tr>
								<tr >
									<td width="18%" height="20">Sl.No.</td>
									<td width="18%" height="20">Service Name</td>          
									<td width="25%">Service Price</td>      
									<td width="25%">Quantity</td>
									<td width="25%" colspan="3">Net Price</td>
								</tr>

				<%				int k=1;
								ArrayList al=null;
								ArrayList apporList = null;
									double discountVal = 0.0;	
									String patid = "";
									String epiid = "";
									String billno = "";
									String episodeType = "";
									String receiptStatus= "";
									double totalamount=0.0;
									 try{
											//for Op episode
											if(request.getAttribute("episodeType")!= null){
												episodeType =(String)request.getAttribute("episodeType");
											}
											if(request.getAttribute("receiptStatus")!= null){
												receiptStatus =(String)request.getAttribute("receiptStatus");
											}
											if(request.getAttribute("apporList")!= null){
												apporList =(ArrayList)request.getAttribute("apporList");
											}
											if(receiptStatus.equalsIgnoreCase("Exists") && (episodeType.equalsIgnoreCase("opd")|| episodeType.equalsIgnoreCase("proc")||episodeType.equalsIgnoreCase("diag")||episodeType.equalsIgnoreCase("hlck"))){
												if(apporList!=null){
													Iterator it = apporList.iterator();
													while(it.hasNext()){	
														PatientPaymentApportionmentTbl pBean=(PatientPaymentApportionmentTbl)it.next();
																double serviceprice=pBean.getPatientContribution();
																double quantity=1;
																double netprice=serviceprice*quantity;
																patid = pBean.getPatientDetailsTbl().getPatientId();
																epiid = pBean.getEpisodeDetailsTbl().getEpisodeId();
																billno = pBean.getEpisodeServiceRenderedTbl().getReceiptId();
																totalamount = totalamount+netprice;
																%>	
												<tr>
													<td width="10%"><%=k%></td>
													<td width="18%"><%=pBean.getEpisodeServiceRenderedTbl().getServiceAlias()%></td>
													<td width="25%"><%=serviceprice%></td>      
													<td width="25%"><%=pBean.getEpisodeServiceRenderedTbl().getQuantity()%></td>
													<td width="25%" colspan=3><%=netprice%></td>
												</tr>
								<%  
																k=k+1; 
													}
												}
											}else{
											
 										al	=	(ArrayList)request.getAttribute("finallist");
										HttpSession recieptSess = request.getSession(true);
										recieptSess.setAttribute("RecieptSess",al);
										
										if(al!=null){
											Iterator it=al.iterator();
											while(it.hasNext()){	
												EpisodeServiceRenderedTbl pBean=(EpisodeServiceRenderedTbl)it.next();
														double serviceprice=(pBean.getServicePrice())/(pBean.getQuantity());
														double quantity=pBean.getQuantity();
														double netprice=serviceprice*quantity;
														//discountVal = pBean.getTotalDiscount();
														patid = pBean.getPatientDetailsTbl().getPatientId();
														epiid = pBean.getEpisodeDetailsTbl().getEpisodeId();
														billno = pBean.getReceiptId();
														totalamount = totalamount+netprice;
														
														%>	
										<tr >
											<td width="10%"><%=k%></td>
											<td width="18%"><%=pBean.getServiceAlias()%></td>
											<td width="25%"><%=serviceprice%></td>      
											<td width="25%"><%=pBean.getQuantity()%></td>
											<td width="25%" colspan=3><%=netprice%></td>
										</tr>
						<%  
														k=k+1; 
												
											}
										}
									 }
									} 
									catch(Exception e1){
									}%> 
								<tr>
									<td width="10%"></td>
									<td width="18%"></td>
									<td width="25%"></td>          
									<td width="25%" align=right>Total</td>  
				  					<td width="25%" colspan="3"><%=totalamount%></td>      
         						</tr>
								<tr>
									<td width="10%"></td>
									<td width="18%"></td>
									<td width="25%"></td>     
									<td width="25%"  align=right>Discount</td> 
									<% String discVal = util.getDiscountAmountByReceiptNo(patid,epiid,bno);
									if(discVal!=null && !discVal.equals("")){
										
									}else{
										discVal = "0.0";
									}
									%>
									
					
			 	<td width="25%" colspan="3"><%=discVal%></td>        
								</tr>  
				<%				double netAmtVal = Double.parseDouble(request.getAttribute("payingAmount").toString());
					
				%>        
						
								<tr >
									<td width="10%"></td>
									<td width="18%"></td>
									<td width="25%"></td> 
									<td width="25%"  align=right>Net Amount</td>  
									<td width="25%" colspan="3"><%=netAmtVal%></td>   
								</tr>
								<%				double OutAmt = Double.parseDouble(request.getAttribute("authAmount").toString());
					
				%> 
									
								<tr>
									<td width="10%"></td>
									<td width="18%"></td>
									<td width="25%"></td> 
									<td width="25%"  align=right>OutStanding Amount</td>  
									<td width="25%" colspan="3"><%=OutAmt%></td>   
								</tr>
								<%	double PAmount = Double.parseDouble(request.getAttribute("payingAmount").toString());%> 
								<tr>
									<td width="10%"></td>
									<td width="18%"></td>
									<td width="25%"></td> 
									<td width="25%"  align=right>Paying Amount</td>  
									<td width="25%" colspan="3"><%=PAmount%></td>   
								</tr>
								<tr>    
									<td align=left colspan="7">Paid Rs.
										<%=PAmount%>/-
										(<script language="JavaScript">
												var value1=<%=PAmount%>;
												var amount=document.write(chequeAmount(value1-0));
										</script>Only)
										<input type="hidden" id="payingAmount" name="payingAmount" value="<%=netAmtVal%>"/>
									</td>
								</tr>
								<tr>
									<td width="18%" height="20">Payment Mode</td>          
									<td width="25%"></td>
									<td width="25%" colspan="3"></td>
								</tr>
								<% String username = ""; 
									UserProfilesTbl user=null;
									HttpSession userSession=request.getSession(false);
									if(userSession.getAttribute("LoginDetails")!=null){
									  user=(UserProfilesTbl)session.getAttribute("LoginDetails");
									}%>
								<tr >
									<td width="18%" height="20">User Name</td>          
									<td width="25%" colspan="3"><%=user.getUserName()%></td>
								</tr>
								<TR>
									<TH colSpan=7 align=right class=tblFooters>
										<input name="print" type="button" value="Print" id="print" onclick="certify();" />
										<input name="logoPrint" type="button" value="WithoutLogoPrint" id="logoPrint" onclick="withoutLogoPrint();" />
										<!-- <input name="pdf" type="button" value="pdf" id="pdf" />  -->
										<input name="back" type="button" value="Back" id="back" onclick="history.back();"  style="display:none;"/>
										<input type="hidden" id="dispatch" name="dispatch"/>
									</TH>
								</TR>
							</tbody>
	 					</td>
					</tr>
				</table>
			</form>
		</div>
	</div>
	</body>
</html>
