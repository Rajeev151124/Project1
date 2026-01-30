<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<%	
	String pid = request.getParameter("patientId");
	String eid = request.getParameter("episodeId");
	String RNo = request.getParameter("receiptNo");
	String pname = request.getParameter("patientName");
	String age = request.getParameter("age");
	String gender = request.getParameter("gender");
	String cdr = request.getParameter("consultingDr");
	String pamount = request.getParameter("payingAmount");
	String discount = request.getParameter("lessDiscount");
	String pmode = request.getParameter("paymentMode");
	String amount = request.getParameter("amount");
%>
 <jsp:useBean id="form" class="com.cgsl.neura.bean.PaymentDetailsTbl" scope="page" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
		<title>Neura Document</title>
		<script>
			function abc(){
			<%HttpSession userses=request.getSession(true);
				ArrayList al=null;		
				al=(ArrayList)userses.getAttribute("paymentlist");%>	
				window.print("outPatientReceipt1.jsp");
			}
			<!--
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
		--></script>
	</head>
	<body onload="abc();">
		<center>
			<FORM name="outpatientbill" action="outpatientbill1.do" method=post>
				<table width="90%" border="0">
					<%  if(request.getAttribute("FormBean")!=null){
							form =(PaymentDetailsTbl)request.getAttribute("FormBean");
						}    	
						String bno = "";
						if(request.getAttribute("form")!=null){
							form =(PaymentDetailsTbl)request.getAttribute("form");
						}	  
						bno = form.getReceiptNo(); %>
					<tr>
						<td colspan="2"><table width="100%">
							<tbody>
								<tr align="left">
									<th height="27" colspan="6" align="center"><h3>NEURA OUTPATIENT BILL</h3></th><br> 
								</tr>
								<tr class=odd width ="100%">
									<td width="25%" height="33"  align=left><b>Patient ID </b></td>
									<td width="25%" >
										<input type="text" id="patientId" maxlength="14" size="20" readonly="readonly" name="patientId" value="<%=pid%>"  onkeypress="return validateAlphaNumericCharacters(event)"/>
									</td>
									<td width="25%" align=left><b>Episode ID</b></td>
									<td width="25%" ><input type="text" id="episodeId" readonly="readonly" size="20" name="episodeId" value="<%=eid%>"/></td>
									<td></td>
								</tr>
								<tr class=odd>
									<td width="13%" align=left><b>Bill No.</b></td>
									<td width="14%" ><input type="text" id="receiptNo" readonly="readonly" size="20" name="receiptNo" value="<%=RNo%>"/></td>
									<td width="18%" height="34" align=left><b>Patient Name</b> </td>
									<td width="25%"><input type="text" id="patientName" readonly="readonly" size="20" name="patientName" value="<%=pname%>"/></td>
									<td></td>
								</tr>
								<tr class=odd>
									<td align=left width="12%"><b>Age</b></td>
									<td width="18%"><input type="text" id="age" readonly="readonly" size="20" name="age" value="<%=age%>"/>
										<input type="hidden" id="dateofBirth" name="dateofBirth"/></td>
									<td align=left width="13%"><b>Gender</b></td>
									<td width="14%"><input type="text" id="gender" readonly="readonly"size="20" name="gender"  value="<%=gender%>"/></td>
									<td></td>
										<input type="hidden" id="paymentMode" name="paymentMode" value="<%=pmode%>"/>
										<input type="hidden" id="lessDiscount" name="lessDiscount" value="<%=discount%>"/>
										<input type="hidden" id="amount" name="amount" value="<%=amount%>"/>
								</tr>
								<tr class="odd">
									<td width="18%" height="37" align=left><b>Consulting Dr.</b> </td>
									<td width="18%" ><input type="text" id="consultingDr" readonly="readonly" size="20" name="consultingDr" value="<%=cdr%>"/></td>
								</tr>
								<tr class=odd>
									<td width="18%" height="20"></td>
									<td width="25%"></td>
									<td width="25%" colspan="3"></td>
								</tr>
								<tr class=odd>
								</tr>
								<tr class=odd>
									<td width="18%" height="20" align="left"><b>Sl.No.<b></td>
									<td width="25%" height="20" align="left"><b>Service Name<b></td>          
									<td width="18%" align="left"><b>Service Price<b></td>      
									<td width="25%" align="left"><b>Quantity<b></td>
									<td width="25%" colspan = "3" align="left"><b>Net Price<b></td>
								</tr>
								<%int k=1;
									ArrayList al22=null; 
									String patid = "";
									String epiid = "";
									try{
										HttpSession recieptSess = request.getSession(false);;
										al22 =(ArrayList) recieptSess.getAttribute("RecieptSess");	
										if(al!=null){
											Iterator it=al22.iterator();
											while(it.hasNext()){	
												PaymentDetailsTbl pBean=(PaymentDetailsTbl)it.next();	
												double serviceprice=(pBean.getSerprice())/(pBean.getQuantity());
												double quantity=pBean.getQuantity();
												double netprice=serviceprice*quantity;
												patid = pBean.getPatientDetailsTbl().getPatientId();
												epiid = pBean.getEpisodeDetailsTbl().getEpisodeId();%>	
								<tr class=odd>
									<td width="10%" align="left"><%=k%></td>
									<td width="18%" align="left"><%=pBean.getSerName()%></td>
									<td width="25%" align="left"><%=serviceprice%></td>      
									<td width="25%" align="left"><%=pBean.getQuantity()%></td>
									<td width="25%" colspan = "3" align="left"><%=netprice%></td>
								</tr>
							<%   k=k+1; 
											}
										}
									}catch(Exception e1){e1.printStackTrace();
									} %> 
								<tr class=odd>
									<td width="10%"></td>
									<td width="18%"></td>
									<td width="25%"></td>          
									<td width="25%" align=right>Total</td>          
								  <%String totamt = util.getTotalAmtByPatidEpidBillNo(patid,epiid,RNo);  %>        
									<td width="25%" colspan="3"><%=totamt%></td>       
								</tr>
								<tr class=odd>
									<td width="10%"></td>
									<td width="18%"></td>
									<td width="25%"></td>     
									<td width="25%"  align=right>Discount</td>         
								<%	String discVal = util.getDiscountAmtByPatidEpidBillNo(patid,epiid,RNo);
									if(discVal!=null){
										if(discVal.equals("")){
											discVal = "0.0";
										}
									}else{
									   discVal = "0.0";
									} %>         
									<td width="25%" colspan="3"><%=discVal%></td>         
								</tr>         
								<%	String netAmtVal = util.getPaidAmtByPatidEpidBillNo(patid,epiid,RNo);%>
								<tr class=odd>
									<td width="10%"></td>
									<td width="18%"></td>
									<td width="25%"></td> 
									<td width="25%"  align=right>Net Amount</td>  
									<td width="25%" colspan="3"><%=netAmtVal%></td>   
								</tr>
								<tr class=odd>
									<td align=left colspan="7"><b>Paid Rs.</b>
									<%=pamount%>/-
									(<script language="JavaScript">
										var value1='<%=pamount%>';
										var amount=document.write(chequeAmount(value1-0));
									</script>Only)
									<input type="hidden" id="payingAmount" name="payingAmount" value="<%=pamount%>"/>
									</td>
								</tr>
								<tr class=odd >
									<td width="25%" height="20"><b>Payment Mode</b></td>          
									<td width="25%"><%=pmode%></td>  
									<td></td>
									<td></td>
									<td></td>
								</tr>
								<TR>
									<TH colSpan=7 align=right class=tblFooters>
									<p>&nbsp;</p>
									<% String username = ""; 
									UserProfilesTbl user=null;
									HttpSession userSession=request.getSession(false);
									if(userSession.getAttribute("LoginDetails")!=null){
									  user=(UserProfilesTbl)session.getAttribute("LoginDetails");
									}%>
									User Name: <%=user.getUserName()%>
									</TH>
								</TR>
							</tbody>
						</td>
					</tr>		
				</table>
			</form>
		</center>
	</body>
</html>