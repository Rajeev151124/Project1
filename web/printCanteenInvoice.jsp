<%@page import="com.cgsl.neura.canteenManagement.CanteenManagementDAO"%>
<%@page import="com.cgsl.neura.bean.CanteenMgmtItemTbl"%>
<%@ page import="org.apache.commons.codec.binary.Base64"%>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.CanteenMgmtHeaderTbl"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.net.InetAddress"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%CanteenManagementDAO dao = new CanteenManagementDAO();%>

<jsp:useBean id="bean" class="com.cgsl.neura.bean.CanteenMgmtHeaderTbl"
	scope="page" />

<%Utility util = Utility.getInstance();%>
<html>
<head>
<style>
body {
	height: 100px;
	width: 18%;
	padding: 0;
	margin: 10px;
	font-family: arial;
}

.main {
	display: inline-block;
}

.invoice {
	font-size: 12px;
}

#billHead {
	align: center
}

.details {
	text-align: center
}

.details>div {
	font-size: 12px;
	padding-top: 2px;
}

.items {
	font-size: 11px;
	text-align: center;
}
</style>
<script>
			window.onload = function() {
	<%			
				String canteenMgmtHdrId	= "";
				SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());	
				SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy");
				
				if(request.getParameter("canteenMgmtHdrId")!=null && !request.getParameter("canteenMgmtHdrId").equals("")){
					canteenMgmtHdrId		=	request.getParameter("canteenMgmtHdrId");
				}
				String canteenInvNo			=   "";
				String payMode		=	"";
				String grandTot			=	"";
				String creditCustName			=	"";
				String totalCgstAmt				=	"";
				String totalAmt				=	"";
				String totalSgstAmt			=	"";
				String genBy		=	"";
				String genDate				=	"";
				Double totAmt				=	0.00;
				Double discountAmt				=	0.00;
				Double invAmt				=	0.00;
				
				String itemId			=   "";
				String itemName		=	"";
				String qty			=	"";
				String price			=	"";
				String customerName			=	"";
				
				CanteenMgmtHeaderTbl cantenHdr = null;
				  ArrayList<CanteenMgmtItemTbl> canteenItem = null; 
				if(canteenMgmtHdrId!=null && !canteenMgmtHdrId.equals("")){
					cantenHdr = (CanteenMgmtHeaderTbl)util.getObject("CanteenMgmtHeaderTbl","canteenMgmtHdrId",canteenMgmtHdrId,0,0);
					canteenItem	=	dao.getCanteenItemRecords(canteenMgmtHdrId,request);
				}
				if(cantenHdr != null) {
					if(cantenHdr.getCanteenMgmtHdrId() != null  && !cantenHdr.getCanteenMgmtHdrId().equals("")) {
						canteenInvNo		=	cantenHdr.getCanteenMgmtHdrId();
					}
					if(cantenHdr.getPayMode() != null && !cantenHdr.getPayMode().equals("")) {
						payMode		=	cantenHdr.getPayMode();
					}
					if(cantenHdr.getGrandTotalAmt() != null) {
						grandTot			=	cantenHdr.getGrandTotalAmt().toString();
					} if(cantenHdr.getMasterCanteencustomerTbl()!= null && !cantenHdr.getMasterCanteencustomerTbl().equals("")) {
						creditCustName			=	cantenHdr.getMasterCanteencustomerTbl().getCustmorName();
					} if(cantenHdr.getTotalCgstAmt() != null) {
						totalCgstAmt			=	cantenHdr.getTotalCgstAmt().toString();
					} if(cantenHdr.getTotalSgstAmt() != null) {
						totalSgstAmt		=	cantenHdr.getTotalSgstAmt().toString();
					}  if(cantenHdr.getTotalAmt() != null) {
						totalAmt		=	cantenHdr.getTotalAmt().toString();
					} if(cantenHdr.getGeneratedBy() != null) {	
						genBy		=	cantenHdr.getGeneratedBy();
					} if(cantenHdr.getGeneratedDateTime() != null){
						genDate = sdf.format(cantenHdr.getGeneratedDateTime());
					}if(cantenHdr.getTotalAmt() != null){
						totAmt = Double.parseDouble(cantenHdr.getTotalAmt().toString());
					}if(cantenHdr.getDisAmt() != null){
						discountAmt = Double.parseDouble(cantenHdr.getDisAmt().toString());
					}
					if(cantenHdr.getMasterCanteencustomerTbl()!= null && !cantenHdr.getMasterCanteencustomerTbl().equals("")){
						customerName = cantenHdr.getMasterCanteencustomerTbl().getCustmorName();
					}
				}
		        if(request.getAttribute("itemList")!=null){
					int weight=0;
					ArrayList itemList =(ArrayList)request.getAttribute("itemList");
							if(itemList!=null && itemList.size()>0){
							Iterator it = itemList.iterator();
							int k = 0;
			      }%>
			
			<%	}%>
				window.print();
			}
			
		</script>
</head>
<body>
	<div class="main">

		<div id="billHead">
			<div class="details">
				<div style="font-weight: bold">Crane Global Solutions Limited</div>
				<div>Sanali Info Park,8-2-120/113,</div>
				<div>Road No.2,Park View Enclave,Banjara Hills,</div>
				<div>Hyderabad,Telangana 500034</div>
				<div>Contact No:040 23555322.</div>

				<hr>
			</div>
			<div class="invoice">
				<div style="font-size: 13px; font-weight: bold; text-align: center">Invoice</div>
				<div>
					<b>Invoice No:<span><%=canteenInvNo%></span></b>
				</div>
				<div>
					Date:
					<%=genDate%></div>
				<div>
					Payment Mode:
					<%=payMode%></div>
				<%if(customerName!=null && customerName!=""){%>
				<div>
					Customer Name:
					<%=customerName%></div>
				<%}%>
			</div>
			<table style="border: 2px;">
				<tr style="font-size: 12px; align: left;">
					<th>Product/Service</th>
					<th>Qty</th>
					<th>Price</th>
					<th>Amount</th>
				</tr>
				<hr>
				</div>
				<% if(request.getAttribute("itemList")!=null){
					ArrayList itemList =(ArrayList)request.getAttribute("itemList");
							if(itemList!=null && itemList.size()>0){
							Iterator it = itemList.iterator();
							int k = 0;
							while(it.hasNext()){
								CanteenMgmtItemTbl itemListForIt		=	(CanteenMgmtItemTbl)it.next(); %>
				<tr class="items">

					<%	if(itemListForIt.getMasterItemCreationTbl()!=null && !itemListForIt.getMasterItemCreationTbl().equals("")){ 
									itemName=itemListForIt.getMasterItemCreationTbl().getItemDesc();
								%>
					<td><%=itemName%></td>
					<%			}if(itemListForIt.getQty() != null && !itemListForIt.getQty().equals("")) { 
									qty = itemListForIt.getQty().toString();
						%>
					<td><%=qty%></td>
					<%}if(itemListForIt.getMasterItemCreationTbl().getPrice() != null && !itemListForIt.getMasterItemCreationTbl().getPrice().equals("")) { 
										price = itemListForIt.getMasterItemCreationTbl().getPrice().toString();
									%>
					<td><%=price%></td>
					<%}if(itemListForIt.getQty() != null && !itemListForIt.getMasterItemCreationTbl().getPrice().equals("")) { 
									invAmt = itemListForIt.getQty()*itemListForIt.getMasterItemCreationTbl().getPrice();
									%>
					<td><%=invAmt%></td>
					<%}%>
				</tr>
				<%	k++;
							}
							}}%>
				<tr>
				<tr class="items">
					<td></td>
					<td colspan="2" valign="middle" align="left">Net Amount</td>
					<td><%=totAmt%></td>
				</tr>
				<tr>
				<tr class="items">
					<td></td>
					<td colspan="2" valign="middle" align="left">CGST Amount</td>
					<td><%=totalCgstAmt%></td>
				</tr>
				<tr>
				<tr class="items">
					<td></td>
					<td colspan="2" valign="middle" align="left">SGST Amount</td>
					<td><%=totalSgstAmt%></td>
				</tr>
				<%	if(discountAmt != null && discountAmt>0 && discountAmt.toString()!=""){%>
				<tr>
				<tr class="items">
					<td></td>
					<td colspan="2" valign="middle" align="left">Discount Amount</td>
					<td><%=discountAmt%></td>
				</tr>
				<%	}%>
				<tr>
				<tr class="items">
					<td></td>
					<td colspan="2" valign="middle" align="left">Grand Total</td>
					<td><%=grandTot%></td>
				</tr>
			</table>
			<hr>
		</div>
	</div>
	<div style="page-break-after: always"></div>
</body>
</html>