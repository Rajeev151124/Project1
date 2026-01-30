<%@page import="java.util.ArrayList"%>
<%@page import="com.cgsl.neura.bean.VendorAdvanceHeaderTbl"%>
<%@ page import="com.cgsl.neura.bean.VendorAdvanceLineItemsTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
<html>
	<head>
		<style>
			.duplicate{
				background-image:url('images/duplicate_watermark.jpg');
				background-size: 750px 650px;
				background-repeat: no-repeat;
			}
			 @page  
			{ 
		size: auto;   /* auto is the initial value */ 

		/* this affects the margin in the printer settings */ 
		margin: 35mm 10mm 25mm 10mm;  
		} 
		</style>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<script>
			window.onload = function() {
	<%			String duplicate="";
				if(request.getParameter("duplicate")!=null && !request.getParameter("duplicate").equals("")){
					duplicate="duplicate";
				}
				SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());	
				SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd-MMM-yy");
				SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm");	
				
				String 	AccountName			=	"";
				String	BankName			= 	"";
				String	Amount				= 	"";
				String  narration			=	"";
				String	CHEQUENo			=	"";
				String	amountword			=	"";
				String 	DrAmount			=	"";
				String 	CrAmount			=	"";
				String 	Narration			=	"";
				String 	amountwords			=	"";
				String 	chequno				=	"";
				String 	receiptNo			=	"";
				String	genBy				=	"";
				String	genDate		=	"";	
				
				VendorAdvanceHeaderTbl  bean	=	null; 
				ArrayList<VendorAdvanceLineItemsTbl>	lineItemList = null;
				
				if(request.getParameter("receiptNo")!=null && !request.getParameter("receiptNo").equals("")){
					System.out.println("-------------"+request.getParameter("receiptNo"));
					String invoiceId		=	request.getParameter("receiptNo");
					lineItemList =	(ArrayList<VendorAdvanceLineItemsTbl>)util.tableDetails("VendorAdvanceLineItemsTbl", "vendorAdvanceHeaderTbl.vendorAdvanceHeaderId", invoiceId); 
					receiptNo	=	invoiceId;
				}
				if(lineItemList!=null && lineItemList.size()>0){
					int i=0;
					for(VendorAdvanceLineItemsTbl itemTbl :  lineItemList){
						bean = itemTbl.getVendorAdvanceHeaderTbl();	
						if(bean!=null){
							receiptNo = bean.getVendorAdvanceHeaderId();
							genDate = sdf2.format(bean.getGeneratedDate());
							genBy = bean.getGeneratedBy();
							if(bean.getMasterGlAccountTbl()!=null){
								AccountName = bean.getMasterGlAccountTbl().getGlAccountLongDesc();	
							}
						}
						break;				
					}
				} 
				String username 		= 	""; 
				UserProfilesTbl user	=	null;
				HttpSession userSession	=	request.getSession(false);
				if(userSession.getAttribute("LoginDetails")!=null){
				  user					=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				}	%>
				window.print();
			}
			function makeArray0() {
				for (i = 0; i<makeArray0.arguments.length; i++)
				this[i] = makeArray0.arguments[i];
			}
			var numbers = new makeArray0('','one','two','three','four','five','six','seven','eight','nine','ten','eleven','twelve','thirteen','fourteen','fifthteen','sixteen','seventeen','eighteen','nineteen');
			var numbers10 = new makeArray0('Zero','ten','twenty','thirty','fourty','fifty','sixty','seventy','eighty','ninety');
			function chequeAmount(input) {
				var rupees = Math.floor(input);
				var paise = Math.round((input*100 - rupees*100));
				console.log(paise);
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
							((lakhs >0 || thousands > 0 || hundreds > 0 || rupees > 0) ? 'RS ' : '') +
							(rupees > 0 ? fN(rupees) + ' ' : '') +
							((Math.floor(input) > 0 && paise > 0) ? 'and ' : '') +
							(paise > 0 ? fN(paise) + ' paise' : '');
							var next=output.substring(3);
							var concat=next.substring(0,1).toUpperCase() + next.substring(1)
					return output.substring(0,3).toUpperCase() + concat + 'And Paisa '+ fN1(paise) +' Only';
			}
			function fN(i) {
				if (i<20) return numbers[i];
				var tens = (i - i % 10) / 10, units = i - (i - i % 10);
				return numbers10[tens] + ((tens > 0 && units > 0) ? '-' : '') + numbers[units];
			}
			function fN1(i) {
				var tens = (i - i % 10) / 10, units = i - (i - i % 10);
				return numbers10[tens] + ((tens > 0 && units > 0) ? '-' : '') + numbers[units];
			}
		</script>
	</head>
	<body class="<%=duplicate%>">
		<div id="content">            
			<div id="wrapper1">
				<table align="center">
					<tr>
						<td><div><strong>CRANE GLOBAL SOLUTIONS</strong></div></td>
					</tr>
					<tr>
						<td><div><strong>SANALI INFO PARK,HYDERABAD</strong></div></td>
					</tr>
					<tr>
						<td><div><strong>DEBIT VOUCHER</strong></div></td>
					</tr>
				</table>
				<table width="100%" border="1" cellspacing="0" cellpadding="0">
					<tr>
						<td>Receipt No</td>
						<td><%=receiptNo %></td>
						<td>Generated By</td>
						<td><%=genBy%></td>
						<td>Generated Date</td>
						<td><%=genDate%></td>
					</tr>
				</table>
				</br></br>
			<% if(lineItemList!=null && lineItemList.size()>0){%>
					<table width="100%" border="1" cellspacing="0" cellpadding="0">
						<tr>
							<th>Account Head</th>
							<th>Debit</th>
							<th>Credit</th>
						</tr>
						<% for(VendorAdvanceLineItemsTbl itemTbl :  lineItemList){%>
							<tr>
								<td align="center" ><%=AccountName %></td>
								<%if(itemTbl.getPostingKey().equalsIgnoreCase("Debit")){%>
									<td align="center"><%=itemTbl.getAmount() %></td>
									<td></td>
								<%}else{%>
									<td></td>
									<td align="center"><%=itemTbl.getAmount() %></td>
								<%} %>
								
							</tr>										
						<% }%>
										
					</table>
			<% }%>
				<table width="100%" border="0" cellspacing="0" cellpadding="0">
					<tr>
						<td colspan="3"><div align="center"><strong>PREPARED BY</strong></div></td>
						<td colspan="3"><div align="center"><strong>AUTHORIZED BY</strong></div></td>
						<td colspan="3"><div align="center"><strong>RECEIVED BY</strong></div></td>
					</tr>
				</table>
			</div>
		</div>
	</body>
</html>