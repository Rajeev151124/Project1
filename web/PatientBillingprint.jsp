<%@ page import="com.cgsl.neura.bean.PatientBillingVO"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="java.util.Iterator"%>
<% Utility util = Utility.getInstance(); %>
<%	String pid = request.getParameter("patientId");
	String eid = request.getParameter("episodeId");
	String RNo = request.getParameter("receiptNo");
	String pname = request.getParameter("patientName");
	String age = request.getParameter("age");
	String gender = request.getParameter("gender");
	String cdr = request.getParameter("consultingDr");
	String pamount = request.getParameter("payingAmount");
	String discount = request.getParameter("lessDiscount");
	//String pmode = request.getParameter("paymentMode");
	String amount = request.getParameter("amount");
	String discounts = request.getParameter("lessDiscount");
	String billno = request.getParameter("billno");
	String refAmt = request.getParameter("refAmt");
	String dueAmt = request.getParameter("dueAmt");
	String payMode = "";
	if(!billno.equals("")){
		payMode = util.getPaymentMode(pid,eid,billno);
	}%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<title>Untitled Document</title>
<LINK href="css/style.css" type=text/css rel=stylesheet>
		<LINK href="css/mainstyle.css" type=text/css rel=stylesheet>
		<LINK href="css/generic.css" type=text/css rel=stylesheet>

<script>
 function abc(){
 <%	HttpSession userses	=	request.getSession(true);
 	ArrayList al		=	null;		
 	al					=	(ArrayList)userses.getAttribute("paymentlist");%>	
	 window.print("outPatientReceipt1.jsp");
  }
</script>
<script language="JavaScript"><!--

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
<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>OUT-PATIENT BILL</h3>    
				</div>
<table width="90%" border="0">
	
  <FORM name="outpatientbill" action="outpatientbill1.do" method=post> 
  <tr>
	<td colspan="2"><table width="100%">
	  <tbody>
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
			<td width="18%" height="34" align=left><b>Patient Name</b> </td>
		  <td width="25%"><input type="text" id="patientName" readonly="readonly" size="20" name="patientName" value="<%=pname%>"/></td>
		  <td width="18%" height="37" align=left><b>Consulting Dr</b> </td>
		  <td width="18%" ><input type="text" id="consultingDr" readonly="readonly" size="20" name="consultingDr" value="<%=cdr%>"/></td>
		  
		  <td></td>


		</tr>
		 <tr class=odd>
		  <td align=left width="12%"><b>Age</b></td>
		  <td width="18%"><input type="text" id="age" readonly="readonly" size="20" name="age" value="<%=age%>"/>
		  <input type="hidden" id="dateofBirth" name="dateofBirth"/></td>
		  <td align=left width="13%"><b>Gender</b></td>
		  <td width="14%"><input type="text" id="gender" readonly="readonly"size="20" name="gender"  value="<%=gender%>"/></td>
		  <td></td>

		  <input type="hidden" id="paymentMode" name="paymentMode" value="<%=payMode%>"/>
		  <input type="hidden" id="lessDiscount" name="lessDiscount" value="<%=discount%>"/>
		  <input type="hidden" id="amount" name="amount" value="<%=amount%>"/>
         
		</tr>
		<%if(!billno.equals("")){%>
		
		<tr class="odd">
		  <td width="13%" align=left><b>Bill No.</b></td>
		  <td width="14%" ><input type="text" id="receiptNo" readonly="readonly" size="20" name="receiptNo" value="<%=billno%>"/></td>
		  </tr>
		  <%}%>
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
 <%int k			=	1;
  ArrayList al22	=	null; 
  try {
	HttpSession recieptSess = request.getSession(false);;
	al22 =(ArrayList) recieptSess.getAttribute("RecieptSess");	
	if(al22 != null){
		Iterator it=al22.iterator();
		while(it.hasNext()){	
			PatientBillingVO pBean	=	(PatientBillingVO)it.next(); 
			double sprice 	= 	pBean.getSerprice();
			int quantity=pBean.getQuantity();
			double netprice=sprice*quantity;%>	
		<tr class=odd>
		  <td width="10%" align="left"><%=k%></td>
		  <td width="18%" align="left"><%=pBean.getSerName()%></td>
		  <td width="25%" align="left"><%=pBean.getSerprice()%></td>      
		  <td width="25%" align="left"><%=pBean.getQuantity()%></td>
		   <td width="25%" colspan = "3" align="left"><%=netprice%></td>
		</tr>
	   <% k=k+1; 
		}
	 } 
  }catch(Exception e1){}  %> 
	   <tr class=odd>
		  <td width="10%"></td>
		  <td width="18%"></td>
		  <td width="25%"></td>          
		  <td width="25%" align=right>Total</td>          
		  <td width="25%" colspan="3"><%=amount%></td> 
		</tr>
		 <tr class=odd>
			<td width="10%"></td>
		  <td width="18%"></td>
		  <td width="25%"></td>     
		  <td width="25%"  align=right>Discount</td>         
		  <td width="25%" colspan="3"><%=discounts%></td>      
         
		</tr> 
		 <tr class=odd>
			<td width="10%"></td>
		  <td width="18%"></td>
		  <td width="25%"></td>     
		  <td width="25%"  align=right>Amount Paid</td>         
		  <td width="25%" colspan="3"><%=pamount%></td>      
         
		</tr> 
		 <tr class=odd>
			<td width="10%"></td>
		  <td width="18%"></td>
		  <td width="25%"></td>     
		  <td width="25%"  align=right>Refund</td>         
		  <td width="25%" colspan="3"><%=refAmt%></td>      
         
		</tr> 
		 <tr class=odd>
			<td width="10%"></td>
		  <td width="18%"></td>
		  <td width="25%"></td>     
		  <td width="25%"  align=right>Amount Due</td>         
		  <td width="25%" colspan="3"><%=dueAmt%></td>      
         
		</tr> 
     <%if(!billno.equals("")){%>
	 <tr class=odd>
	    <td width="25%" height="20"><b>Payment Mode</b></td>          
		<td width="25%"><%=payMode%></td>  
		<td></td>
		<td></td>
		<td></td>
	</tr> 
	<%}%>	
	<tr>
	<th colSpan=7 align=right class=tblFooters>
		 <html:hidden property="dispatch" value="error"/>
		 <p>&nbsp;</p>
		 <% String username = ""; 
		   HttpSession userSession=request.getSession(false);
			if(userSession.getAttribute("LoginUser") != null) {
			  username = userSession.getAttribute("LoginUser").toString();
			}%>
		  User Name: <%=username%>		 
	</th>
	</tr>
	</table>
	</tr>  
	</table></td>
  </tr></table>
  </div>
  </div>
</body>
</html>
