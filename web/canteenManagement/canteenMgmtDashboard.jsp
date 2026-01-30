<!DOCTYPE html>
<%@page import="com.cgsl.neura.bean.CanteenMgmtItemTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterProductCategoryTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.canteenManagement.CanteenManagementDBAction"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="com.cgsl.neura.bean.CanteenMgmtHeaderTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); %>
<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	<title>..:: Neura - Canteen Mgmt ::..</title>
	<style type="text/css">
		
		html,body {
			height:100%;
			width:100%;
			margin:0;
			padding:0;
		}
		#container {
			padding-left: 200px;
			padding-right: 190px;
			margin-top:10px;
		}
		#container .column {
			position: relative;
			float: left;
		}
		#center {
			padding: 10px 20px;
			width: 100%;
		}
		#left {
			width: 180px;
			padding: 0 10px;
			right: 240px;
			margin-left: -100%;
			border-radius:50px;
			overflow-y:scroll;
		}
		#right {
			width: 130px;
			padding: 0 10px;
			margin-right: -100%;
		}
		#footer {
			clear: both;
		}
		
		/* IE hack */
		* html #left {
			left: 150px;
		}
		/* Make the columns the same height as each other */
		#container {
			overflow: hidden;
		}
		p {
			color: #555;
		}
		nav ul {
			list-style-type: none;
			margin-left:20px;
			padding: 0;
			
		}
		#header {
			height:15%;
			padding: 0.5em;
			background-color: darkcyan;
			border-radius:50px;
		}
#header>.hdrInnr{
	border-radius:10px;
	background-color:#f0d9d5;
	border :1px solid black;
	position: relative;
    min-height: 1px;
   float:left;	
	width: 20%;
	height:70%;
	margin-top:1%;
	margin-right: 0.7%;
	margin-left:2.9%;
	font-size: 16px;
	font-weight: bold;
	box-shadow: 0 0 3px 0px;
}

#header>.hdrInnr>.ttl{
	position:relative;
	left:5px;
	top:5px;
}
#header>.hdrInnr>.price>div{
	position: relative;
    top:40%;
	left:45%;
}
#header>.hdrInnr>.invoive{	 
    position:absolute;	
	left: 35%;
	bottom:0px;
}

		#left {
			background: #2e5174;;
			text-align: center;
			height:45em;
		}
		#right {
			background: #F7FDEB;
		}
		#center {
			background: #fff;
		}

		#container .column {
			padding-top: 1em;
		}

/* button */
.push_button {
	position: relative;
	width:94%;
	height:40px;
	text-align:center;
	color:#FFF;
	text-decoration:none;
	line-height: 31px;
	font-family:'Oswald', Helvetica;	
	margin-top: 30px;
}
.push_button:before {
	background:#f0f0f0;
	background-image:-webkit-gradient(linear, 0% 0%, 0% 100%, from(#D0D0D0), to(#f0f0f0));
	
	-webkit-border-radius:50%;
	-moz-border-radius:50%;
	border-radius:50%;
	
	-webkit-box-shadow:0 1px 2px rgba(0, 0, 0, .5) inset, 0 1px 0 #FFF; 
	-moz-box-shadow:0 1px 2px rgba(0, 0, 0, .5) inset, 0 1px 0 #FFF; 
	box-shadow:0 1px 2px rgba(0, 0, 0, .5) inset, 0 1px 0 #FFF;
	
	position: absolute;
	content: "";
	
	z-index: -1;
}

.push_button:active {
	-webkit-box-shadow:0 1px 0 rgba(255, 255, 255, .5) inset, 0 -1px 0 rgba(255, 255, 255, .1) inset;
	top:5px;
}
.push_button:active:before{
	top: -11px;
	bottom: -5px;
	content: "";
}

.red {
	text-shadow:-1px -1px 0 #A84155;
	background: #D25068;
	border:1px solid #D25068;
	
	background-image:-webkit-linear-gradient(top, #F66C7B, #D25068);
	background-image:-moz-linear-gradient(top, #F66C7B, #D25068);
	background-image:-ms-linear-gradient(top, #F66C7B, #D25068);
	background-image:-o-linear-gradient(top, #F66C7B, #D25068);
	background-image:linear-gradient(to bottom, #F66C7B, #D25068);
	
	-webkit-border-radius:50%;
	-moz-border-radius:50%;
	border-radius:50%;
	
	-webkit-box-shadow:0 1px 0 rgba(255, 255, 255, .5) inset, 0 -1px 0 rgba(255, 255, 255, .1) inset, 0 4px 0 #AD4257, 0 4px 2px rgba(0, 0, 0, .5);
	-moz-box-shadow:0 1px 0 rgba(255, 255, 255, .5) inset, 0 -1px 0 rgba(255, 255, 255, .1) inset, 0 4px 0 #AD4257, 0 4px 2px rgba(0, 0, 0, .5);
	box-shadow:0 1px 0 rgba(255, 255, 255, .5) inset, 0 -1px 0 rgba(255, 255, 255, .1) inset, 0 4px 0 #AD4257, 0 4px 2px rgba(0, 0, 0, .5);
}

.red:hover {
	background: #F66C7B;
	background-image:-webkit-linear-gradient(top, #D25068, #F66C7B);
	background-image:-moz-linear-gradient(top, #D25068, #F66C7B);
	background-image:-ms-linear-gradient(top, #D25068, #F66C7B);
	background-image:-o-linear-gradient(top, #D25068, #F66C7B);
	background-image:linear-gradient(top, #D25068, #F66C7B);
}

#footer{
	position:relative;
	top:10px;
	height:5%;
	background-color:darkcyan;
	text-align:right;
	color:white;
	font-weight:bold;
	font-size:14px;
	
}
#footer>span{
	position:relative;
	top:30%;
	right:20px;
}
	</style>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
	<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
    <link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
	<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/>
	<link rel="stylesheet" type="text/css" href="css/jquery.sidr.light.css">
	<link rel="stylesheet" type="text/css" href="css/uploadImageZoom.css">
	<link rel="stylesheet" type="text/css" href="css/clinicalRecordDashBoard.css">
	<script src="autocompleteManager/jquery-1.8.3.js"></script>    
	<script src="autocompleteManager/jquery-ui.js"></script>
		<script language="javaScript" type="text/javascript" src="js/generic.js"></script>
	<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
	<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
    	<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
	
<script>

		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
				//$('#saveForm').submit();
			}
function winOpen(){
	//window.open('createBillForCanteen.jsp','','width=1300,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
	window.open('canteenDashboardAction.do?dispatch=dispCantBill','','width=1600,height=1000,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
	//var url='canteenDashboardAction.do?dispatch=dispCantBill';
	//var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
}
	$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		
		String totSales = util.getTotalSalesAmtAndCountForCanteen();
		String totalSalesAmt = "";
		String totalSalesInvCount ="";
		String totalDiscAmt = "";
		String totalDiscInvCount ="";
		String totalRefAmt = "";
		String totalRefcInvCount ="";
		String totalCreditAmt = "";
		String totalCreditInvCount ="";
		
		//System.out.println("===  totSales   ====="+totSales);
		if(totSales!=null && totSales!=""){
			String[] totSalesWithCount = totSales.split(",");
			if(totSalesWithCount[0]!=null && totSalesWithCount[0]!=""){
			 	totalSalesAmt = totSalesWithCount[0];
			}else{
				totalSalesAmt="0.00";
			}
			if(totSalesWithCount[1]!=null && totSalesWithCount[1]!=""){
				totalSalesInvCount = totSalesWithCount[1];
			}
			 
		}
		String totDiscount = util.getTotalDiscountAmtAndCountForCanteen();
		
		if(totDiscount!=null && totDiscount!=""){
			String[] totDiscountWithCount = totDiscount.split(","); 
			
				if(totDiscountWithCount[0]!=null && totDiscountWithCount[0]!=""){
					totalDiscAmt = totDiscountWithCount[0];
				}else{
					totalDiscAmt="0.00";
				}
				if(totDiscountWithCount[1]!=null && totDiscountWithCount[1]!=""){
					totalDiscInvCount = totDiscountWithCount[1];
				}
		}
		String totRefund = util.getTotalRefundAmtAndCountForCanteen();
		
		if(totRefund!=null && totRefund!=""){
			String[] totRefundWithCount = totRefund.split(","); 
			 if(totRefundWithCount[0]!=null && totRefundWithCount[0]!=""){
				 totalRefAmt = totRefundWithCount[0];
				}else{
					totalRefAmt="0.00";
				}
				if(totRefundWithCount[1]!=null && totRefundWithCount[1]!=""){
					totalRefcInvCount = totRefundWithCount[1];
				}
		}
	
		String creditAmt = util.getTotalcreditAmtAndCountForCanteen();
		
	if(creditAmt!=null && creditAmt!=""){
			String[] totalCreditCount = creditAmt.split(","); 
			 
			 if(totalCreditCount[0]!=null && totalCreditCount[0]!=""){
				 totalCreditAmt = totalCreditCount[0];
				}else{
					totalCreditAmt="0.00";
				}
				if(totalCreditCount[1]!=null && totalCreditCount[1]!=""){
					totalCreditInvCount = totalCreditCount[1];
				}
		}
		
		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Canteen Management', 
			            message:  '<%=status%>', 
			            timeout:   3000 
			        });
		<%		}	%>		
				
			});
</script>	
</head>

<body>

	<div id="header">
			<div class="hdrInnr">
					<div class="ttl">Total Sales for Today</div>
					<div class="price"><div>Rs.<span style="color:green"><%=totalSalesAmt%></span></div></div>
					<div class="invoive">No. Of Invoice : <%=totalSalesInvCount%></div>
			</div>
			<div class="hdrInnr">
					<div class="ttl">Total Discounts for Today</div>
					<div class="price"><div>Rs.<span style="color:green"><%=totalDiscAmt%></span></div></div>
					<div class="invoive">No. Of Invoice :<%=totalDiscInvCount%></div>
			</div>
			<div class="hdrInnr">
					<div class="ttl">Total Refunds for Today</div>
					<div class="price"><div>Rs.<span style="color:green"><%=totalRefAmt%></span></div></div>
					<div class="invoive">No. Of Invoice :<%=totalRefcInvCount%></div>
			</div>
			<div class="hdrInnr">
					<div class="ttl">Total Credit till Today</div>
					<div class="price"><div>Rs.<span style="color:green"><%=totalCreditAmt%></span></div></div>
					<div class="invoive">No. Of Invoice :<%=totalCreditInvCount%></div>
			</div>
	</div>

	<div id="container">
		<div id="center" class="column">
		</div>
		<nav id="left" class="column">
			<ul>
				<li><button class="push_button red" onClick="winOpen()">Create Bill</button></li>
				<!--<li><button class="push_button red" ></button></li>
				<li><button class="push_button red" ></button></li>
				<li><button class="push_button red" ></button></li>
				<li><button class="push_button red" ></button></li>
				<li><button class="push_button red" ></button></li>-->		
			</ul>
		</nav>
	</div>
	<div id="footer"><span>Crane Global Solutions Limited</span></div>
</body>

</html>