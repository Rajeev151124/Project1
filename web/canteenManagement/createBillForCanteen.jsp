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
<jsp:useBean id="form" class="com.cgsl.neura.bean.CanteenMgmtHeaderTbl" scope="page" />
<jsp:useBean id="itemForm" class="com.cgsl.neura.bean.CanteenMgmtItemTbl" scope="page" />
<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	<title>Neura : Canteen Mgmt</title>	
	<style type="text/css">
		
	html,body {
			height:100%;
			width:100%;
			margin:0;
			padding:0;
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

		p {
			color: #555;
		}

		 #footer>ul>li {
			 margin-top:10px;
			list-style-type: none;
			margin-left:20px;
			padding: 0;	
			float:left;
		}
		#header {
			height:10%;			
			background-color:#FFF;;
		}
		#container{
			height:75%;			
		}
#container >.conInnr{
	position: relative;
    min-height: 1px;	
	margin-top:1%;
	margin-right: 0.7%;
	margin-left:2.9%;
	font-size: 16px;
	font-weight: bold;
	box-shadow: 0 0 3px 0px;
	border:2px solid red;
	float:left;
	height:100%;
border-radius:10px;	
}
#header>.hdrInnr{	
	background-color:#1264bd;
	border :1px solid black;
	position: relative;
    min-height: 1px;
	float:left;	
	height:50%;
	margin-top:1%;
	margin-right: 0.7%;
	margin-left:2.9%;
	font-size: 16px;
	font-weight: bold;
	box-shadow: 0 0 3px 0px;
	text-align:center;
	font-size:25px;
	color:#FFF;
}
#header>.hdrLeft{
	width: 20%;
}
#header>.hdrMiddle{
	width: 50%;
}

#header>.hdrRight{
	width: 15%;
}
#container>.conLeft{
	width: 20%;
}
#container>.conLeft>#product{
	height:60%;	
	overflow-y:scroll;
}
#container>.conLeft>#product>ul{
	list-style-type:none;
	padding: 5px;
}
#container>.conLeft>#product>ul>li{
	padding-top:5px;
}
#container>.conLeft>#product>ul>li>.billprd{
	width:100%;
	background-color:#1264bd;
	color:white;
	border-radius:5px;
	font-size:10px;
	font-weight:bold;
}
#container>.conLeft>#product>ul>li>.billprd>.billAmt{
	text-align:right;
	position:relative;
	bottom:50%;
	right:10%;
}
#container>.conLeft>#product>ul>li>.billprd>.billItm,#container>.conLeft>#product>ul>li>.billprd>.billQty{
	padding-left:2%;
}
#container>.conLeft>#product>ul>li>.billprd>.billQty{
}
#container>.conLeft>#billAmount{
	height:35%;
	margin-top:0px;
}
#container>.conMiddle{
	width: 50%;
}


#container>.conRight{
	width: 15%;
	overflow-y: scroll;
}


/* button */

.btn {
	display: inline-block;
	color: #666;
	background-color: #eee;
	text-transform: uppercase;
	letter-spacing: 2px;
	font-size: 12px;
	padding: 10px 30px;
	border-radius: 5px;
	-moz-border-radius: 5px;
	-webkit-border-radius: 5px;
	border: 1px solid rgba(0,0,0,0.3);
	border-bottom-width: 3px;
}

	.btn:hover {
		background-color: #e3e3e3;
		border-color: rgba(0,0,0,0.5);
	}
	
	.btn:active {
		background-color: #CCC;
		border-color: rgba(0,0,0,0.9);
	}


.btn.btn-red {
	background-color: #E48681;
	border-color: rgba(0,0,0,0.3);
	text-shadow: 0 1px 0 rgba(0,0,0,0.5);
	color: #FFF;
}

	.btn.btn-red:hover {
		background-color: #DA4F49;
		border-color: rgba(0,0,0,0.5);
	}
	
	.btn.btn-red:active {
		background-color: #B32C24;
		border-color: rgba(0,0,0,0.9);
	}

#footer{
	position:relative;
	top:10px;
	height:10%;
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
.conRight,.conMiddle,.conLeft{
	background-color:#FFF;
}

.conRight>ul>li{
	list-style-type:none;
	padding:7px;
	cursour:ponter;
}
.conRight>ul>li>.imgDiv{
	width: 70px;
	border: 5px solid #786161;
	border-radius: 15px;
	box-shadow: 0 0 3px 0 black;
	background-color: wheat;
	padding:0px;
}
.conRight>ul>li>.imgDiv:hover{
	border: 5px solid red;
	box-shadow: 0 0 5px 0 black;
}
.imageActive{
	border: 5px solid red;
	box-shadow: 0 0 5px 0 black;
}
.conRight>ul>li>div>img{
	margin: auto;
	display: block;
	align:center;
	width:40px;
	height:40px;
}
.conRight>ul>li>.imgDiv>div{
text-align: center;
display: block;
margin: auto;
font-size: 11px;
	
}
#container>.conMiddle>ul>li{
	list-style-type:none;
	float:left;
	padding-left:3px;
	padding-top:3px;
}
#container>.conMiddle>ul>li>.imgDiv{
	width: 71px;
    border: 5px solid #786161;
    border-radius: 15px;
    box-shadow: 0 0 3px 0 black;
    background-color: wheat;
    padding: 3px;
    margin: auto;
}
#container>.conMiddle>ul>li>.imgDiv>img{
	margin: auto;
    display: block;
    width: 60px;
    height: 57px
}

#container>.conMiddle>ul>li>.imgDiv>div{
text-align: center;
display: block;
margin: auto;
font-size: 15px;	
}
#container>.conMiddle>ul>li>.itemBtn{
	text-align: center;
	margin-top: 5px;
}
.btnItm{
	font-size: 17px;
	padding: 1px 7px;
	background-color:#1264bd;
	border-color: rgba(0,0,0,0.3);
	text-shadow: 0 1px 0 rgba(0,0,0,0.5);
	color: #FFF;
}
.btnItm:hover {
		background-color: #3d638c;
		border-color: rgba(0,0,0,0.5);
	}
	
.btnItm:active {
	background-color: #CCC;
	border-color: rgba(0,0,0,0.9);
}
.modifiedSty{
	width:35px;
	height:20px;
}
.close{
	background-color: red;
    margin-left: 92%;
    position: relative;
    top: 17px;
    color: white;
    cursor: pointer;
    border-radius: 27%;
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
<script language="javaScript" type="text/javascript" src="js/clinicalRecordLoadScript.js"></script>
<script src="autocompleteManager/cgslJquery.js"></script>
<script src="autocompleteManager/jquery-ui.js"></script>
<script src="js/jquery.ui.timepicker.js"></script>
<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
<script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript">
</script>
<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
<script type="text/javascript" src="js/jquery.blockUI.js"></script>
<script type="text/javascript" src="js/jquery.session.js"></script>
<script type="text/javascript" src="js/jquery.sidr.min.js"></script>
<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
<script language="javaScript" type="text/javascript" src="js/calendar.js"></script>
<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
	<script>
	var paymentStatus;
	var recalldiscountPer=0;
	<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				//alert("in set "+target);
				all=document.getElementsByTagName('input')
			for (i = 0; i < all.length; i++) {
					all[i].disabled = false;
				}
				
				document.saveForm.dispatch.value	=	target;	
				//$('#saveForm').submit();
			}
			//window.onload = function() {
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Canteen Management', 
			            message:  '<%=status%>', 
			            timeout:   3000 
			        });
<%		}	%>	
		<%if(request.getAttribute("printStatus") != null && request.getAttribute("printStatus").equals("save")) {
				String canteenMgmtHdrId 	=	(String) request.getAttribute("canteenMgmtHdrId");   	%>
					printCanteenInv('<%=canteenMgmtHdrId%>');
					//printCanteenToken('<%=canteenMgmtHdrId%>');
		<%		}	%>		
				//loadValues();
			});
		//}
			function printCanteenInv(canteenHdrId) {
				var canteenMgmtHdrId=document.getElementById("canteenMgmt").value;			
					var queryString 	= 	"";	 	 
					queryString 		= 	queryString +"canteenMgmtHdrId="+canteenHdrId;   
					MM_openBrWindow('printCanteenInvoice.jsp?'+queryString,'','scrollbars=yes,width=250,height=450');		
			}
			function printCanteenToken(canteenHdrId) {
				var canteenMgmtHdrId=document.getElementById("canteenMgmt").value;				
					var queryString 	= 	"";	 					
					queryString 		= 	queryString +"canteenMgmtHdrId="+canteenHdrId;   
					MM_openBrWindow('printCanteenToken.jsp?'+queryString,'','scrollbars=yes,width=200,height=150');	
			}
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			function recallHoldRecords(){
				//window.open('createBillForCanteen.jsp','','width=1300,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				//window.open('canteenDashboardAction.do?dispatch=recallHoldRecordsDisplay','123','width=500,height=200');
				var url='recallSfS.jsp';
				var targetWin = window.open(url,'_blank','width=850,height=650');
			}
			function cancelSFS(){
				var url='cancelCanteenBillSfS.jsp';
				var targetWin = window.open(url,'_blank','width=850,height=650');
			}
			function customerSFS(){
				var url='customerCanteenBillSFS.jsp';
				var targetWin = window.open(url,'_blank','width=850,height=650');
			}
			function returnSFS(){
				var url='returnCanteenSfS.jsp';
				var targetWin = window.open(url,'_blank','width=850,height=650');
			}
								$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#searchItem" ).autocomplete({
											minLength: 2,
											source: "ajaxAction.do?dispatch=searchAllCanteenItemsList",
											open: function(event, ui) {
											$(this).autocomplete("widget").css({
												"width": 600
											});					
											},
											select: function( event, ui ) {
												//alert("In select "+ui.item.id +"-"+ui.item.name+"@"+ui.item.price);
												$("#itemId").val( ui.item.id );																								
												$( "#itemDesc" ).val( ui.item.name );
												$( "#price" ).val( ui.item.price );
												console.log(ui.quantityItem);
												//getItemData();
												//$('#prdctUl').empty();
												console.log(ui.item.id+'@'+ui.item.price,ui.item.name,ui.item.cgstPer,ui.item.sgstPer,ui.quantityItem);
												//getItemData(ui.item.id+'@'+ui.item.price,ui.item.name,'2.5','2.5','1');
												getItemData(ui.item.id+'@'+ui.item.price,ui.item.name,ui.item.cgstPer,ui.item.sgstPer,'1');
												document.getElementById("searchItem").value='';												
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("canteenMgmt").value='';
													//document.getElementById("itemDesc").value='';
													//document.getElementById("price").value='';
													/* document.getElementById("salPosition").value='';
													document.getElementById("salStartDate").value='';
													document.getElementById("salEndDate").value='';	 */												
													return false;
												}
											}
										}).keyup(function() {
										//alert("keyup()");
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
											.append( "<a>" + item.code + "-" + item.name + "</a>" )
											.appendTo( ul );
											
										};										
									});
			
		function loadValues() {
			var total=new Number(0);
		<% 	
		if(request.getAttribute("formBeanHdrList") != null && !request.getAttribute("formBeanHdrList").equals("")) {
			ArrayList	hdr	=	(ArrayList)request.getAttribute("formBeanHdrList");
			if(hdr.size()>0){ 
				Iterator hdrListIt	=	hdr.iterator();	
				//int ep	=	1;
				while(hdrListIt.hasNext()){
					CanteenMgmtHeaderTbl hdrList		=	(CanteenMgmtHeaderTbl)hdrListIt.next(); 
					if(hdrList.getCanteenMgmtHdrId() != null) { 
					%>
						document.getElementById("canteenMgmt").value		=	'<%=hdrList.getCanteenMgmtHdrId()%>';												
						//alert(document.getElementById("canteenMgmt").value);						
					<%}if(hdrList.getGrandTotalAmt() != null) { 
					%>
						document.getElementById("grandTotAmt").value		=	'<%=hdrList.getGrandTotalAmt()%>';
						
					<%}if(hdrList.getTotalAmt() != null) { %>
						document.getElementById("totAmt").value		=	'<%=hdrList.getTotalAmt()%>';
					<%}if(hdrList.getDisPerc() != null && !hdrList.getDisPerc().equals("")) { %>
						document.getElementById("discountPer").value		=	'<%=hdrList.getDisPerc()%>';
					<%}if(hdrList.getPayMode() != null && !hdrList.getPayMode().equals("")) { %>
						document.getElementById("payMode").value		=	'<%=hdrList.getPayMode()%>';
					<%}if(hdrList.getCardNo() != null && !hdrList.getCardNo().equals("")) { %>
						document.getElementById("cardDetails").value		=	'<%=hdrList.getCardNo()%>';
					<%}if(hdrList.getTotalCgstAmt() != null && !hdrList.getTotalCgstAmt().equals("")) { %>
						document.getElementById("cgstAmt").value		=	'<%=hdrList.getTotalCgstAmt()%>';
					<%}if(hdrList.getTotalSgstAmt() != null && !hdrList.getTotalSgstAmt().equals("")) { %>
						document.getElementById("sgstAmt").value		=	'<%=hdrList.getTotalSgstAmt()%>';
			<%}
				//ep++;
				}
			}
		}
		
		if(request.getAttribute("formBeanItemList") != null && !request.getAttribute("formBeanItemList").equals("")) {
			ArrayList	item	=	(ArrayList)request.getAttribute("formBeanItemList");
			if(item.size()>0){
				Iterator itemListIt	=	item.iterator();	
				int ep	=	1;
				while(itemListIt.hasNext()){
					CanteenMgmtItemTbl itemList		=	(CanteenMgmtItemTbl)itemListIt.next(); 
					if(itemList.getMasterItemCreationTbl()!=null && !itemList.getMasterItemCreationTbl().equals("")){ 
					%>
							document.getElementById("itemId<%=ep%>").value	 	 = 	'<%=itemList.getMasterItemCreationTbl().getItemId()%>';
							document.getElementById("itemDesc<%=ep%>").value	 	 = 	'<%=itemList.getMasterItemCreationTbl().getItemDesc()%>';
							
			<%			}if(itemList.getQty() != null && !itemList.getQty().equals("")) { 
			%>
							document.getElementById("quantityItem<%=ep%>").value	 	 = 	'<%=itemList.getQty()%>';
						<%}if(itemList.getPrice() != null && !itemList.getPrice().equals("")) { 
						%>
						document.getElementById("billAmtId<%=ep%>").value	 	 = 	'<%=itemList.getPrice()%>';
					<%}
				ep++;
				}
			}
		}
				
		%>	
		
		}
	<%
	  ArrayList<Object[]> list	=	new ArrayList<Object[]>();
		if(request.getAttribute("categoryList")!=null){
			list	=	(ArrayList)request.getAttribute("categoryList");
		}
		if(list!=null && list.size()>0){
			int size	=	list.size();
			for(int i = 0; i < size; i++){ 	
				
				Object[] ed	=	(Object[])list.get(i);		%>
				//<tr>
				<%	
					if(ed[0]!=null && !ed[0].equals("")){%>
				<%	}else{%>
				<%	}
					if(ed[1]!=null && !ed[1].equals("")){%>
				<%	}else{%>
				<%	}%>									
				//</tr>
		<% 	 }list.clear();
		}%>	
		
									function getCanteenSearchSFS(cateenInfo){
										paymentStatus='';
										var paymentMode = '';
										  if(cateenInfo!=""){
											//alert("====cateenInfo====== "+cateenInfo);											  
											          console.log('cateenInfo');
											          console.log(cateenInfo);
													  
													  if(cateenInfo[0]!=null && cateenInfo[0]!=""){
														 //alert("cateenInfo[10] "+cateenInfo[]);
														 document.getElementById("canteenMgmt").value=cateenInfo[0];
														// document.getElementById("empId").disabled = false;
														// document.getElementById("empId").readOnly = true;
													    }if(cateenInfo[1]!=null && cateenInfo[1]!=""){														
															//document.getElementById("payMode").value=cateenInfo[1];	
															var custList = document.getElementById("credit");
															paymentMode = cateenInfo[1];
															if(paymentMode=='cash'){															
																$("input[name=payMode][value="+paymentMode+"]").prop('checked', true);
															}else if(paymentMode=='credit'){
																$("input[name=payMode][value="+paymentMode+"]").prop('checked', true);
																
																if(cateenInfo[10]!=null && cateenInfo[10]!=""){																
																	document.getElementById('credit').style.display='block';																
																	$("select[name='credit'] option[value="+cateenInfo[10]+"]").attr("selected", true);																																												
																}
															}else if(paymentMode=='card'){
																
																$("input[name=payMode][value="+paymentMode+"]").prop('checked', true);
																document.getElementById('cardDetails').style.display='block';
																if(cateenInfo[13]!=null && cateenInfo[13]!=""){
																	document.getElementById("cardDetails").value=cateenInfo[13];
																}
															}
													    }if(cateenInfo[2]!=null && cateenInfo[2]!=""){
															document.getElementById("grandTotAmtBold").innerHTML=cateenInfo[2];
															document.getElementById("grandTotAmt").value=cateenInfo[2];
														}if(cateenInfo[3]!=""){	
															document.getElementById("holdStatus").value=cateenInfo[3];														  
													    }if(cateenInfo[4]!=null && cateenInfo[4]!=""){
															//document.getElementById("credit").value=cateenInfo[4];														
													    }if(cateenInfo[5]!=null && cateenInfo[5]!=""){
														  document.getElementById("holdBy").value=cateenInfo[5];
													    }if(cateenInfo[6]!=null && cateenInfo[6]!=""){
																document.getElementById("cgstAmtBold").innerHTML=cateenInfo[6];
																document.getElementById("cgstAmt").value=cateenInfo[6];
														}if(cateenInfo[7]!=null && cateenInfo[7]!=""){
															document.getElementById("sgstAmtBold").innerHTML	=cateenInfo[7];
															document.getElementById("sgstAmt").value=cateenInfo[7];
														}if(cateenInfo[8]!=null && cateenInfo[8]!=""){
															document.getElementById("totAmtBold").innerHTML	=cateenInfo[8];
															document.getElementById("totAmt").value	=cateenInfo[8];	
														}
														if(cateenInfo[12]!=null && cateenInfo[12]!=""){
															recalldiscountPer=cateenInfo[12];
															enableDiscount();
														} 
														//alert("cant info "+cateenInfo[9]);
												
													if(cateenInfo!=""){										  
											          console.log('cateenInfo');
											          console.log(cateenInfo);
														
														if(cateenInfo[9]!=null && cateenInfo[9]!=""){
															paymentStatus=cateenInfo[9];
															
														}
															
														/* document.getElementById('save').disabled=true;		
														document.getElementById('resetProfessional').disabled=true;		
														document.getElementById('update').disabled=false; 
														document.getElementById('view').disabled=false; */		
											        //}	
										  																														
														if(cateenInfo[0]!=null && cateenInfo[0]!=""){
														  $.ajax({
															type: "GET",
															url: "ajaxAction.do?dispatch=getCanteenItemList&canteenMgmtHdrId="+cateenInfo[0],
															dataType:"json",
															success: function(data){
																if(data.Messages.length){
																/* alert("data.Messages.length -- "+data.Messages.length);
																alert("data.Messages -- "+data.Messages);
																alert("data -- "+data); */
																console.log(data.Messages)
																$('#prdctUl').empty();
																data.Messages.forEach(val=>{
																	console.log(val);
	
																//alert(val.itemId+'@'+val.billAmtId+','+val.itemDesc+','+val.cgstPercentage+','+val.sgstPercentage);
																	//getItemData(val.itemId+'@'+val.billAmtId,val.itemDesc,'2.5','2.5','1');//val.cgstPercentage,val.sgstPercentage																	
																	getItemData(val.itemId+'@'+val.billAmtId,val.itemDesc,val.cgstPercentage,val.sgstPercentage,val.quantityItem);//val.cgstPercentage,val.sgstPercentage
																	})	
																	  if((recalldiscountPer != null || recalldiscountPer != undefined || recalldiscountPer != '' )&& recalldiscountPer > 0){
																		document.getElementById('discountPer').value=recalldiscountPer;
																		getDisCountAmount(recalldiscountPer);
																		
																		//alert(recalldiscountPer);
																	} 	 															
																}
															}
														});
										  
										    } 											
										  } 																																										
									    }
		}
	</script>
</head>
<body style="background-color: #F0F9FB;">
	<div id="header">
			<div class="hdrInnr hdrLeft">
				Take Away	
			</div>
			<div class="hdrInnr hdrMiddle">
				Item List	
			</div>
			<div class="hdrInnr hdrRight">
				Categories	
			</div>
	</div>
	<form id="saveForm" name="saveForm" action="canteenDashboardAction.do" method="post">
		<table><tr>
		<td  width="10%" align="right">Search</td>
		<td  width="10%" ><input type="right" id="searchItem" name="searchItem" maxlength="40" /> </td>
		</tr></table>
	<div id="container">
			<div class="conInnr conLeft">
				<div id="product">
					<ul id="prdctUl" style="line-height: 15px;">
						
					</ul>
				</div>
				<div id="billAmount">
					<table>
						<tr>
							<td ><input type="hidden" id="totAmt" name="totAmt" value='0'><b >Total Amount : <span id="totAmtBold" value="">0</span></b></td>
						</tr>
						<tr id="discountPerRow" style="display:none">
							<td><b>%<b><input type="text" id="discountPer" name="discountPer" value="" placeholder="Enter Discount %" onblur="getDisCountAmount(this.value)"></td>
							<td><input type="button" id="discountbtn"  value="cancel" onClick="cancelDiscount()"></td>
						</tr>
						<tr>
							<td > <input type="hidden" id="cgstAmt" name="cgstAmt" value='0'><b >CGST Amount : <span id="cgstAmtBold" name="cgstAmtBold" value="">0</span></b></td>
						</tr>					
						<tr>
							<td ><input type="hidden" id="sgstAmt" name="sgstAmt" value='0'><b >SGST Amount : <span id="sgstAmtBold" name="sgstAmtBold" value="">0</span></b></td>
						</tr>
						<tr>
							<td ><input type="hidden" id="disAmt" name="disAmt" value='0'><b >Discount Amount : <span id="disAmtBold" name="disAmtBold" value="">0</span></b></td>
						</tr>
						<tr>
							<td><input type="hidden" id="grandTotAmt" name="grandTotAmt" value='0'><b>Grand Total Amount : <span id="grandTotAmtBold" name="grandTotAmtBold" value="">0</span></b></td>
						</tr>
						<tr id="refundRow" >
							<td><input type="hidden" id="refundAmt" name="refundAmt" value='0'><b>Refund Amount : <span id="refundAmtBold" name="refundAmtBold" value="">0</span></b></td>
						</tr>
					</table>
				<input type="radio"  name="payMode" checked id="payMode" value="cash"   style="border-style:none;margin-left:0px;font-size:11px;" onchange="paymentMode('cash')"/><label style="font-size:10px;">Cash</label>
				<input type="radio"  name="payMode"  id="payMode" value="card"  style="border-style:none;margin-left:0px;font-size:11px;"   onchange="paymentMode('card')"/><label style="font-size:10px;">Card</label>
				<input type="radio"  name="payMode"  id="payMode" value="credit" style="border-style:none;margin-left:0px;font-size:11px;" onchange="paymentMode('credit')"/><label style="font-size:10px;">Customer</label>                                
				<input type ="text"   name="cardDetails" id="cardDetails" class="input_field_medium validate[required,minSize[4]]"  maxlength="4" placeholder="Last 4 Digits Card Number " style="border-style:none;margin-left:0px;font-size:9px;display:none;"/>
					<select id="credit" name="credit" class="input_field_mdropdown validate[required]" style="display:none">
											<option value="" >Select</option>
											<%
											try {
												Hashtable ht = util.getCustmorList();
												ArrayList listOfIds = (ArrayList) ht.get("Ids");
												int id = 0;
												String desc = "";
												for (int i = 0; i < listOfIds.size(); i++) {
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();%>
												<option  value="<%=id%>"><%=desc%></option>
									<%			}
											} catch (Exception ex) {
												ex.printStackTrace();
											}%>
					</select>
				
				</div>				
			</div>
			<div class="conInnr conMiddle" id="conMiddle">
				<input type="hidden" id="lilength" name="lilength"	value='0'>
				<ul id='myul'>
				</ul>	
			</div>
			<div class="conInnr conRight" id="conRight">									
					<ul>
					<% 	try {
						Hashtable ht		= 	util.getCategoryList();
						ArrayList listOfIds =	(ArrayList)ht.get("Ids");
						int id			=	0;
						String desc			=	"";
						if(listOfIds != null) {
							for(int i=0;i<listOfIds.size();i++) {
								id 			=	Integer.parseInt(listOfIds.get(i).toString());
								desc 		= 	ht.get(id).toString();
								%>							
							<li>
								<div class="imgDiv" onclick="getFavItemsFromCategory('<%=id%>','productCategoryId')">
									<img src="data:image/png;base64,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">
									<div><%=desc%></div>
								</div>
							</li>
					<%		  	}
						    }
						      } catch (Exception ex) {
							   ex.printStackTrace();
									}	%>
									</ul>
			</div>
	</div>
	<div id="footer" class="footer">
	<table align="left">
			<tr>

			<!--	<td><button id="paymentBtn" class="btn btn-red" onclick="set('createBill');" >Payment</button></td> 					-->	
				<td ><input type="submit" class="btn btn-red" id="paymentBtn" name="paymentBtn" value="Payment" onclick="set('createBill');"/> </td>
				<td id="customerPaymentBtn" style="display:none"><input type="submit" class="btn btn-red" id="customerPayment" name="customerPayment" value="Customer Payment" onclick="set('customerBillPayment');" /> </td>
		
				<!-- <td><button class="btn btn-red" onClick="recallHoldRecords()"  >Recall</button></td> -->
				<td><input type="button" class="btn btn-red" id="recallBtn" name="recallBtn" value="Recall" onClick="recallHoldRecords()" /> </td>
				<!-- <td><button class="btn btn-red"  >Hold</button></td> -->
				<td><input type="submit" class="btn btn-red" id="holdBtn" name="holdBtn" value="Hold" onclick="set('holdBill');" /> </td>
				<td><input type="button" class="btn btn-red" value="Discount" onclick="enableDiscount()"></td>
				
				<td><input type="button" class="btn btn-red" id="returnBtn" name="returnBtn" value="Return Recall" onClick="returnSFS()" /> </td>
				<td id="returnBillBtn" style="display:none"><input type="submit" class="btn btn-red" id="returnBill" name="returnBill" value="Return Bill" onclick="set('returnBill');" /> </td>			
				<td><input type="button" class="btn btn-red" id="cancelBtn" name="cancelBtn" value="Cancel Recall" onClick="cancelSFS()" /> </td>
				<td id="cancelBillBtn" style="display:none"><input type="submit" class="btn btn-red" id="cancelBill" name="cancelBill" value="Cancel Bill" onclick="set('cancelBill');" /> </td>
				<td><input type="button" class="btn btn-red" id="CustomerRecall" name="CustomerRecall" value="Customer Recall" onClick="customerSFS()" /> </td>
		<input type="hidden" id="dispatch" name="dispatch" />
		<input type="hidden" id="holdStatus" name="holdStatus" />
		<input type="hidden" name="canteenMgmt" id="canteenMgmt"/>
		<input type="hidden" name="holdBy" id="holdBy"/>
		<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />				
			</tr>
			</table>
			</form>
	</div>
	 <div id="patientCategory"></div>
</body>
		<script>
		document.getElementById('lilength').value= '0';
				var ulList=document.getElementById('prdctUl')
				var liList=ulList.getElementsByTagName("li");
				var discont=0;
			function getItemData(){
			console.log(arguments)
				var avaProductId;
				var itemDesc;
				var itemAmount;
				var itemCode;
				var cgstPer;
				var cgstAmt;
				var sgstPer;
				var sgstAmt;
				var discountAmount=discont;
				var quantityItem=1;
			if(arguments[4]){
				avaProductId=getProductId(arguments[0].split('@')[0]);
				itemDesc=arguments[1];
				itemAmount=arguments[0].split('@')[1];
				itemCode=arguments[0].split('@')[0];
				cgstPer=arguments[2];
				sgstPer=arguments[3];
				quantityItem=arguments[4];
				cgstAmt=getAmount(parseFloat(itemAmount)*parseInt(quantityItem),discountAmount,cgstPer,sgstPer,'cgst');
				sgstAmt=getAmount(parseFloat(itemAmount)*parseInt(quantityItem),discountAmount,cgstPer,sgstPer,'sgst');
				//alert(itemAmount+','+discountAmount+','+cgstPer+','+sgstPer+'-------'+itemAmount+','+discountAmount+','+cgstPer+','+sgstPer)
				//alert(cgstAmt+','+sgstAmt)
			}else{
				avaProductId=getProductId(this.name.split(',')[0].split('@')[0]);
				itemDesc=this.value;
				itemAmount=this.name.split(',')[0].split('@')[1];
				itemCode=this.name.split('@')[0];
				cgstPer=this.name.split(',')[2];
				sgstPer=this.name.split(',')[3];
				cgstAmt=getAmount(itemAmount,discountAmount,cgstPer,sgstPer,'cgst');
				sgstAmt=getAmount(itemAmount,discountAmount,cgstPer,sgstPer,'sgst');				
			}
			if(liList.length == 0 || avaProductId =='-1'){
				//alert(document.getElementById('lilength').value);
				document.getElementById('lilength').value= parseInt(document.getElementById('lilength').value)+1;
				var ul=document.getElementById('prdctUl');
				var listItem = document.createElement('li');
				listItem.setAttribute('value',itemCode);
				listItem.setAttribute('id','listId'+''+(parseInt(liList.length)+1));
				//listItem.value=itemCode;
				
				var itemIdValue = document.createElement('input');
				itemIdValue.type="hidden";
				itemIdValue.value=itemCode;
				itemIdValue.name='itemId'+''+(Number(liList.length)+1);
				itemIdValue.setAttribute('id','itemId'+''+(Number(liList.length)+1));
				//alert("paymentStatus== "+paymentStatus);
				if(paymentStatus=='return'){
					var checkboxDiv = document.createElement('div');
					checkboxDiv.setAttribute('class','retChk');
					var checkbox = document.createElement('input');
					checkbox.type = "checkbox";
					checkbox.name = "retChk"+''+(Number(liList.length)+1);
					checkbox.value = "no";
					checkbox.id = "retChk"+''+(Number(liList.length)+1);
					checkbox.onchange =getChangeOfCHeckBox;
					checkboxDiv.appendChild(checkbox)
					
					//enable refund row
					//document.getElementById('discountPerRow').style.display='block';
					document.getElementById('returnBillBtn').style.display='block'; 
					
					document.getElementById('cancelBillBtn').disabled=false;
					document.getElementById('paymentBtn').style.display='none';
					document.getElementById('cancelBill').style.display='none';	
					document.getElementById('customerPaymentBtn').style.display='none';						
					}else if(paymentStatus=='cancelBill'){	
					//document.getElementById('returnBillBtn').disabled=false;	 	
					document.getElementById('cancelBillBtn').style.display='block';
																				
					document.getElementById('paymentBtn').style.display='none';
					
					document.getElementById('customerPaymentBtn').style.display='none';	
					document.getElementById('returnBillBtn').style.display='none';
				}else if(paymentStatus=='customerRecall'){	
											
					document.getElementById('customerPaymentBtn').style.display='block'; 
					document.getElementById('paymentBtn').style.display='none'; 
					document.getElementById('returnBill').style.display='none'; 
					document.getElementById('cancelBill').style.display='none'; 
					$("input[name=payMode][value="+credit+"]").prop('checked', true);
				//	$("select[name='credit'] option[value='++']").attr("selected", true);
					//document.getElementById('paymentBtn').disabled=true;	 	style.display = "none";					
					
					$('#paymentBtn').prop('disabled', true);
					//document.getElementById('returnBillBtn').disabled=false;	 	
					//document.getElementById('cancelBillBtn').style.display='block';
						
						//$(".conLeft :input").attr("disabled", true);						
						//$("#prdctUl :input").attr("disabled", true);						
						document.getElementById('conMiddle').style.pointerEvents = 'none';
						document.getElementById('conRight').style.pointerEvents = 'none';
						document.getElementById('prdctUl').style.pointerEvents = 'none';
						document.getElementById('billAmount').style.pointerEvents = 'none';
						$(".retChk :input").attr("disabled", false);						 
						$('.close').css({pointerEvents: "none"})
				} 
				var itemIdDesc = document.createElement('input');
				itemIdDesc.type="hidden";
				itemIdDesc.value=itemDesc;
				itemIdDesc.name='itemDesc'+''+(parseInt(liList.length)+1);
				itemIdDesc.setAttribute('id','itemDesc'+''+(parseInt(liList.length)+1));
				
				var close=document.createElement('div');
				close.setAttribute('class','close');
				var closeCnt=document.createTextNode('X');
				close.onclick=deleteRow;
				
				var billprd=document.createElement('div');
				billprd.setAttribute('class','billprd');
				
				var billItm=document.createElement('div');
				billItm.setAttribute('class','billItm');
				
				var billItmCnt=document.createTextNode(itemDesc);
				
				var billAmt=document.createElement('div');
				billAmt.setAttribute('class','billAmt');
				//billAmt.setAttribute('id','billAmtId'+''+(parseInt(liList.length)+1));
				billAmt.value=itemAmount;
				
				var billAmtCnt=document.createElement('span');
				billAmtCnt.setAttribute('class','billamtt');
				var sc=document.createTextNode(itemAmount * quantityItem);
				billAmtCnt.appendChild(sc);
				
				var billAmtId = document.createElement("input");
				billAmtId.type="hidden";
				billAmtId.value=itemAmount * quantityItem;
				billAmtId.setAttribute('class','hidBillamtt');
				billAmtId.setAttribute('id','billAmtId'+''+(parseInt(liList.length)+1));
				billAmtId.setAttribute('name','billAmtId'+''+(parseInt(liList.length)+1));
				
				var billQty=document.createElement('div');
				billQty.setAttribute('class','billQty');
				
				billQtyCnt=document.createTextNode("Qty:");
				
				var qtyBtn=document.createElement('span');
				qtyBtn.setAttribute('class','qtyBtn');
				
				var text = document.createElement("input");
				text.type="text";
				text.value=quantityItem;
				if(arguments[4] != undefined){
					//text.readOnly =true;
				}				
				text.setAttribute('class','modifiedSty');
				text.setAttribute('id','quantityItem'+''+(parseInt(liList.length)+1));
				text.setAttribute('name','quantityItem'+''+(parseInt(liList.length)+1));
				text.onblur = getQuantityItem;
				
				var decrementBtn = document.createElement("input");
				decrementBtn.type="button";
				decrementBtn.value="-";
				decrementBtn.onclick = getIncDec;
				
				var incrementBtn = document.createElement("input");
				incrementBtn.type="button";
				incrementBtn.value="+";
				incrementBtn.onclick = getIncDec;
				
				
				//cgst
				var cgst = document.createElement('input');
				cgst.type="hidden";
				cgst.value=cgstPer+','+cgstAmt;
				cgst.name='cgst'+''+(parseInt(liList.length)+1);
				cgst.setAttribute('id','cgst'+''+(parseInt(liList.length)+1));
				//sgst
				var sgst = document.createElement('input');
				sgst.type="hidden";
				sgst.value=sgstPer+','+sgstAmt;
				sgst.name='sgst'+''+(parseInt(liList.length)+1);
				sgst.setAttribute('id','sgst'+''+(parseInt(liList.length)+1));
				//discount
				disamnt=discont < 100 ?(parseFloat(billAmtId.value)-
							parseFloat(cgst.value.split(',')[1])-
							parseFloat(cgst.value.split(',')[1])
							)*(parseFloat(discont)/100):parseFloat(billAmtId.value);
				
				var discount = document.createElement('input');
				discount.type="hidden";
				discount.value = disamnt;
				discount.name='discount'+''+(parseInt(liList.length)+1);
				discount.setAttribute('id','discount'+''+(parseInt(liList.length)+1));				
				
				
				
				billAmt.appendChild(billAmtId);
				billAmt.appendChild(billAmtCnt);
				close.appendChild(closeCnt);
				qtyBtn.appendChild(text);
				if(paymentStatus=='return'){
					billQty.appendChild(checkboxDiv);
				}
				billQty.appendChild(billQtyCnt);
				billQty.appendChild(decrementBtn);
				billQty.appendChild(qtyBtn);
				billQty.appendChild(incrementBtn);
				billItm.appendChild(billItmCnt);
				billprd.appendChild(billItm);
				billprd.appendChild(billQty);
				billprd.appendChild(billAmt);
				
				listItem.appendChild(itemIdValue);
				listItem.appendChild(itemIdDesc);
				listItem.appendChild(close);
				listItem.appendChild(billprd);								
				listItem.appendChild(cgst);								
				listItem.appendChild(sgst);								
				listItem.appendChild(discount);								
				ul.appendChild(listItem);
			}else if(avaProductId !='-1'){
				amount= liList[avaProductId].id
				document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[3].value=parseInt(document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[3].value)+1;
				//document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[0].value=document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[2].value;
				document.getElementById(liList[avaProductId].id).getElementsByClassName('billamtt')[0].innerHTML=parseFloat(document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[3].value) * parseFloat(document.getElementById(liList[avaProductId].id).getElementsByClassName('billAmt')[0].value)+'.00';
				document.getElementById(liList[avaProductId].id).getElementsByClassName('hidBillamtt')[0].value=document.getElementById(liList[avaProductId].id).getElementsByClassName('billamtt')[0].innerHTML;
				
				document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[6].value=(document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[6].value.split(',')[0])+','+
																										getAmount((document.getElementById(liList[avaProductId].id).getElementsByClassName('hidBillamtt')[0].value),
																										(document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[8].value),
																										(document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[6].value.split(',')[0]),
																										(document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[7].value.split(',')[0]),'cgst');
																										
				document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[7].value=(document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[7].value.split(',')[0])+','+
																										getAmount((document.getElementById(liList[avaProductId].id).getElementsByClassName('hidBillamtt')[0].value),
																										(document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[8].value),
																										(document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[6].value.split(',')[0]),
																										(document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[7].value.split(',')[0]),'sgst');
				//document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[6].value=(document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[6].value.split(',')[0])+','+getAmount((document.getElementById(liList[avaProductId].id).getElementsByClassName('hidBillamtt')[0].value),(document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[6].value.split(',')[0]));
				//document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[7].value=(document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[7].value.split(',')[0])+','+getAmount((document.getElementById(liList[avaProductId].id).getElementsByClassName('hidBillamtt')[0].value),(document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[7].value.split(',')[0]));
				//discount
				disamnt=discont < 100 ?(parseFloat(document.getElementById(liList[avaProductId].id).getElementsByClassName('hidBillamtt')[0].value)-
							parseFloat(document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[6].value.split(',')[1])-
							parseFloat(document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[7].value.split(',')[1])
							)*(parseFloat(discont)/100):parseFloat(document.getElementById(liList[avaProductId].id).getElementsByClassName('hidBillamtt')[0].value)
						
					document.getElementById(liList[avaProductId].id).getElementsByTagName('input')[8].value=Math.floor(disamnt*100)/100;
			 }
				getAllCalulatedValue();
			}
			/* function getCalculateValue(){	
				//alert(this.parentNode.parentNode.nextElementSibling.nextElementSibling.innerHTML);
				this.parentNode.parentNode.nextElementSibling.nextElementSibling.innerHTML=parseFloat(this.parentNode.parentNode.nextElementSibling.nextElementSibling.value)* parseFloat(this.value);
				this.parentNode.parentNode.nextElementSibling.value;
				console.log(this.value=parseInt(this.value)+1);
			} */
			
			function getQuantityItem(){
				
				getItemQnt = ((this.value != null || this.value != undefined || this.value != '') && this.value > 0) ?this.value:1;
				
				document.getElementById(this.id).value=getItemQnt;
				
				this.parentNode.parentNode.nextElementSibling.children[1].innerHTML=parseInt(getItemQnt)*parseInt(this.parentNode.parentNode.nextElementSibling.value);
				this.parentNode.parentNode.nextElementSibling.children[0].value=parseInt(this.parentNode.children[0].value)*parseInt(this.parentNode.parentNode.nextElementSibling.value);
				
				document.getElementById(this.parentElement.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[6].value=
				(document.getElementById(this.parentElement.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[6].value.split(',')[0])+','+
					getAmount((document.getElementById(this.parentElement.parentElement.parentElement.parentElement.id).getElementsByClassName('hidBillamtt')[0].value),
							(document.getElementById(this.parentElement.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[8].value),
							(document.getElementById(this.parentElement.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[6].value.split(',')[0]),
							(document.getElementById(this.parentElement.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value.split(',')[0]),'cgst')
							
				document.getElementById(this.parentElement.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value=
				(document.getElementById(this.parentElement.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value.split(',')[0])+','+
					getAmount((document.getElementById(this.parentElement.parentElement.parentElement.parentElement.id).getElementsByClassName('hidBillamtt')[0].value),
							(document.getElementById(this.parentElement.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[8].value),
							(document.getElementById(this.parentElement.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[6].value.split(',')[0]),
							(document.getElementById(this.parentElement.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value.split(',')[0]),'sgst')
							
				getAllCalulatedValue();
			}
			
			
			//getting of CGST and SGST Amount
			function getAmount(itemAmount,discountAmount,cgstPer,sgstPer,typeGst){				
				gst = 100+parseFloat(cgstPer)+parseFloat(sgstPer);
				finalAmount=((parseFloat(itemAmount)-discountAmount)/gst)*100;
				cgstAmoun=(finalAmount*(parseFloat(cgstPer)/100)).toFixed(2);
				sgstAmoun=(finalAmount*(parseFloat(sgstPer)/100)).toFixed(2);
				
				console.log(finalAmount+'--'+discountAmount+'--'+cgstAmoun+'--'+sgstAmoun);
				return typeGst=='cgst'?cgstAmoun:sgstAmoun;		
			}
			
			function getProductId(itemCode){
				var existingId='-1';
				//alert(ulList);
				for(i=0;i<liList.length;i++){
					//alert(liList[i].value);
					if(itemCode==liList[i].value){
						existingId=i;
						return existingId;
					}
				}
				return existingId;
				//console.log(ulList);
				//alert(itemCode);
			}
			function getIncDec(){
				if(this.value=='+'){
					console.log(this.parentNode.nextElementSibling.children[0]);
					this.previousElementSibling.children[0].value=parseInt(this.previousElementSibling.children[0].value)+parseInt(1);
					this.parentNode.nextElementSibling.children[1].innerHTML=parseInt(this.previousElementSibling.children[0].value)*parseInt(this.parentNode.nextElementSibling.value);
					this.parentNode.nextElementSibling.children[0].value=parseInt(this.previousElementSibling.children[0].value)*parseInt(this.parentNode.nextElementSibling.value);
					
					document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[6].value=(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[6].value.split(',')[0])+','+
																																		getAmount((document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByClassName('hidBillamtt')[0].value),
																																		(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[8].value),
																																		(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[6].value.split(',')[0]),
																																		(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value.split(',')[0]),'cgst');
																																		
																																		
					document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value=(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value.split(',')[0])+','+
																																		getAmount((document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByClassName('hidBillamtt')[0].value),
																																		(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[8].value),
																																		(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[6].value.split(',')[0]),
																																		(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value.split(',')[0]),'sgst');
					
					//discount
					disamnt=discont < 100 ?(parseFloat(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByClassName('hidBillamtt')[0].value)-
							parseFloat(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[6].value.split(',')[1])-
							parseFloat(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value.split(',')[1])
							)*(parseFloat(discont)/100):parseFloat(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByClassName('hidBillamtt')[0].value);
						
					document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[8].value=Math.floor(disamnt*100)/100;
					
				}else if(this.value=='-'){
					this.nextElementSibling.children[0].value=this.nextElementSibling.children[0].value <= 1?'1': parseInt(this.nextElementSibling.children[0].value)-parseInt(1);
					this.parentNode.nextElementSibling.children[1].innerHTML=parseInt(this.nextElementSibling.children[0].value)*parseInt(this.parentNode.nextElementSibling.value);
					this.parentNode.nextElementSibling.children[0].value=parseInt(this.nextElementSibling.children[0].value)*parseInt(this.parentNode.nextElementSibling.value);
					if(paymentStatus=='return'){
						//alert('aaaa'+document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByClassName('retChk')[0].children[0].value);
						
						disamnt=discont < 100 ?(parseFloat(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByClassName('hidBillamtt')[0].value)
							//parseFloat(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value.split(',')[1])-
							//parseFloat(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[8].value.split(',')[1])
							)*(parseFloat(discont)/100):parseFloat(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByClassName('hidBillamtt')[0].value);
						//alert(disamnt)
						/* alert(parseFloat(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByClassName('hidBillamtt')[0].value)+'===='+
						parseFloat(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value.split(',')[1])+'===='+
						parseFloat(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[8].value.split(',')[1])+'===='+
						discont
						) */
					document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[9].value=Math.floor(disamnt*100)/100;
					document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value=(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value.split(',')[0])+','+
																																		getAmount((document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByClassName('hidBillamtt')[0].value),
																																		(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[9].value),
																																		(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value.split(',')[0]),
																																		(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[8].value.split(',')[0]),'cgst');
																																		
					document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[8].value=(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[8].value.split(',')[0])+','+
																																		getAmount((document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByClassName('hidBillamtt')[0].value),
																																		(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[9].value),
																																		(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value.split(',')[0]),
																																		(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[8].value.split(',')[0]),'sgst');
					
					
					if(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByClassName('retChk')[0].children[0].value =='yes'){
						getAllReturnCalulatedValue();
					}					
					}else{
						document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[6].value=(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[6].value.split(',')[0])+','+
																																		getAmount((document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByClassName('hidBillamtt')[0].value),
																																		(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[8].value),
																																		(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[6].value.split(',')[0]),
																																		(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value.split(',')[0]),'cgst');
																																		
					document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value=(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value.split(',')[0])+','+
																																		getAmount((document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByClassName('hidBillamtt')[0].value),
																																		(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[8].value),
																																		(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[6].value.split(',')[0]),
																																		(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value.split(',')[0]),'sgst');
					
					//discount
					
					disamnt=discont < 100 ?(parseFloat(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByClassName('hidBillamtt')[0].value)-
							parseFloat(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[6].value.split(',')[1])-
							parseFloat(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[7].value.split(',')[1])
							)*(parseFloat(discont)/100):parseFloat(document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByClassName('hidBillamtt')[0].value);
						
					document.getElementById(this.parentElement.parentElement.parentElement.id).getElementsByTagName('input')[8].value=Math.floor(disamnt*100)/100;
					}
					
				}
				if(paymentStatus !='return'){
					getAllCalulatedValue();
				}
			}
			function getChangeOfCHeckBox(){
				this.value= this.value =='yes'?'no':'yes';
				//console.log(this.parentNode.parentNode.getElementsByTagName('input'));
				//this.parentNode.parentNode.getElementsByTagName('input')[1].disabled=true
				getAllReturnCalulatedValue();
			}
			
			function deleteRow(){
				//alert(this.parentNode.id);
				//alert(liList[0].getElementsByCLassName('billAmt').id);
				document.getElementById(this.parentNode.id).remove();
				document.getElementById('lilength').value= parseInt(document.getElementById('lilength').value)-1;
						for(i=0;i<liList.length;i++){
							liList[i].getElementsByTagName('input')[0].id='itemId'+(i+1);
							liList[i].getElementsByTagName('input')[0].name='itemId'+(i+1);
							liList[i].getElementsByTagName('input')[1].id='itemDesc'+(i+1);
							liList[i].getElementsByTagName('input')[1].name='itemDesc'+(i+1);
							liList[i].getElementsByTagName('input')[3].id='quantityItem'+(i+1);
							liList[i].getElementsByTagName('input')[3].name='quantityItem'+(i+1);
							liList[i].getElementsByTagName('input')[5].id='billAmtId'+(i+1);
							liList[i].getElementsByTagName('input')[5].name='billAmtId'+(i+1);
							liList[i].getElementsByTagName('input')[6].name='cgst'+(i+1);
							liList[i].getElementsByTagName('input')[6].name='cgst'+(i+1);
							liList[i].getElementsByTagName('input')[7].name='sgst'+(i+1);
							liList[i].getElementsByTagName('input')[7].name='sgst'+(i+1);
							liList[i].getElementsByTagName('input')[8].name='discount'+(i+1);
							liList[i].getElementsByTagName('input')[8].name='discount'+(i+1);
							//liList[i].nextElementSibling.name=('itemId'+''+(i+1));
							}
							getAllCalulatedValue();
			}
			
			function getDisCountAmount(val){
				if(parseFloat(document.getElementById('discountPer').value) > 100){
					alert('discount per should not greater than 100');
					document.getElementById('discountPer').value=0;
					addDiscountPer(discont);
				}else{
						if(val !=undefined || val != null){
							//alert(val);
							discont=parseFloat(val);
							addDiscountPer(discont);
							getAllCalulatedValue();
						}
					
				}
				
			}
			function addDiscountPer(discont){
				for(i=0;i<liList.length;i++){
					disamnt= discont < 100?(parseFloat(liList[i].getElementsByClassName('hidBillamtt')[0].value))*(parseFloat(discont)/100):parseFloat(liList[i].getElementsByClassName('hidBillamtt')[0].value);
					sc=((recalldiscountPer != null || recalldiscountPer != undefined || recalldiscountPer != '')&& recalldiscountPer >0 && paymentStatus=='return')?8:7
					cg=((recalldiscountPer != null || recalldiscountPer != undefined || recalldiscountPer != '' )&& recalldiscountPer >0 && paymentStatus=='return')?7:6
					dc=((recalldiscountPer != null || recalldiscountPer != undefined || recalldiscountPer != '' )&& recalldiscountPer >0 && paymentStatus=='return')?9:8;
					//alert(recalldiscountPer+'--'+dc+'--'+sc+'--'+cg)
					document.getElementById(liList[i].id).getElementsByTagName('input')[dc].value=Math.floor(disamnt*100)/100;
					
					document.getElementById(liList[i].id).getElementsByTagName('input')[sc].value=document.getElementById(liList[i].id).getElementsByTagName('input')[sc].value.split(',')[0]+','
																								+getAmount(liList[i].getElementsByClassName('hidBillamtt')[0].value,
																								disamnt,
																								document.getElementById(liList[i].id).getElementsByTagName('input')[cg].value.split(',')[0],
																								document.getElementById(liList[i].id).getElementsByTagName('input')[sc].value.split(',')[0],
																								'cgst');
																								
					document.getElementById(liList[i].id).getElementsByTagName('input')[cg].value=document.getElementById(liList[i].id).getElementsByTagName('input')[cg].value.split(',')[0]+','
																								+getAmount(liList[i].getElementsByClassName('hidBillamtt')[0].value,
																								disamnt,
																								document.getElementById(liList[i].id).getElementsByTagName('input')[cg].value.split(',')[0],
																								document.getElementById(liList[i].id).getElementsByTagName('input')[sc].value.split(',')[0],
																								'cgst')
				}
				getAllCalulatedValue();
			}
				var netAmount;
				var totalAmount;
				var refundAmount;
				var totalCgstAmout;
				var totalSgstAmout;
				var totalDiscountAmount;
				var netRefundAmount;
				var refundDiscountAmount;
				var refundCgstAmout;
				var refundSgstAmout;
				var cgstPer;
				var sgstper;
			function getAllCalulatedValue(){
				netAmount=0;
				totalAmount=0;
				refundAmount=0;
				totalCgstAmout=0;
				totalSgstAmout=0;
				totalDiscountAmount=0;
				netRefundAmount=0;
				refundDiscountAmount=0;
				refundCgstAmout=0;
				refundSgstAmout=0;
				cgstPer=2.5;
				sgstper=2.5;
				for(i=0;i<liList.length;i++){
					if(paymentStatus=='return'){
						//console.log(liList[i].getElementsByClassName('retChk')[0].children[0].value);
						if(liList[i].getElementsByClassName('retChk')[0].children[0].value == 'no'){
							totalAmount= parseFloat(totalAmount)+parseFloat(liList[i].getElementsByClassName('hidBillamtt')[0].value);
						}else{							
							refundAmount=parseFloat(refundAmount)+parseFloat(liList[i].getElementsByClassName('hidBillamtt')[0].value);
							refundCgstAmout=parseFloat(refundCgstAmout)+parseFloat(document.getElementById(liList[i].id).getElementsByTagName('input')[7].value.split(',')[1]);
							refundSgstAmout=parseFloat(refundSgstAmout)+parseFloat(document.getElementById(liList[i].id).getElementsByTagName('input')[8].value.split(',')[1]);
							refundDiscountAmount=parseFloat(refundDiscountAmount)+parseFloat(document.getElementById(liList[i].id).getElementsByTagName('input')[9].value)							
						}
						 var inputField = liList[i].getElementsByTagName('input')[7];  // Assuming it's the 8th input field
    if (inputField) {
        var inputValue = inputField.value;
        if (inputValue && inputValue.includes(',')) {
            var parts = inputValue.split(',');
            if (parts.length > 1) {
                var cgstValue = parseFloat(parts[1]);
                if (!isNaN(cgstValue)) {
                    totalCgstAmout += cgstValue;
                } else {
                    console.error("Invalid CGST value: " + parts[1]);
                }
            } 
        } 
    } 
	 var inputField1 = liList[i].getElementsByTagName('input')[8];  // Assuming it's the 8th input field
    if (inputField1) {
        var inputValue1 = inputField1.value;
        if (inputValue1 && inputValue1.includes(',')) {
            // Split by comma and check if there are at least two parts
            var parts = inputValue1.split(',');
            if (parts.length > 1) {
                var sgstValue = parseFloat(parts[1]);
                if (!isNaN(sgstValue)) {
                    totalSgstAmout += sgstValue;
                } else {
                    console.error("Invalid CGST value: " + parts[1]);
                }
            } 
        } 
    } 
	var inputField2 = liList[i].getElementsByTagName('input')[9];  // Assuming it's the 8th input field
    if (inputField2) {
        var inputValue2 = inputField2.value;
        if (inputValue2 && inputValue2.includes(',')) {
            var parts = inputValue2.split(',');
            if (parts.length > 1) {
                var discountAm = parseFloat(parts[1]);
                if (!isNaN(discountAm)) {
                    totalDiscountAmount += discountAm;
                } else {
                    console.error("Invalid CGST value: " + parts[1]);
                }
            } 
        } 
    } 
						
					}else{
						
						refundCgstAmout=0;
						refundSgstAmout=0;
						refundDiscountAmount=0;
						//console.log(document.getElementById(liList[i].id).getElementsByTagName('input')[7].value);
						totalAmount= parseFloat(totalAmount)+parseFloat(liList[i].getElementsByClassName('hidBillamtt')[0].value);
						 var inputField = liList[i].getElementsByTagName('input')[6];  // Assuming it's the 8th input field
    if (inputField) {
        var inputValue = inputField.value;
        if (inputValue && inputValue.includes(',')) {
            var parts = inputValue.split(',');
            if (parts.length > 1) {
                var cgstValue = parseFloat(parts[1]);
                if (!isNaN(cgstValue)) {
                    totalCgstAmout += cgstValue;
                } else {
                    console.error("Invalid CGST value: " + parts[1]);
                }
            } 
        } 
    } 
						var inputField1 = liList[i].getElementsByTagName('input')[7];  // Assuming it's the 8th input field
    if (inputField1) {
        var inputValue1 = inputField1.value;
        if (inputValue1 && inputValue1.includes(',')) {
            var parts = inputValue1.split(',');
            if (parts.length > 1) {
                var sgstValue = parseFloat(parts[1]);
                if (!isNaN(sgstValue)) {
                    totalSgstAmout += sgstValue;
                } else {
                    console.error("Invalid CGST value: " + parts[1]);
                }
            } 
        } 
    } 
						var inputField2 = liList[i].getElementsByTagName('input')[8];  // Assuming it's the 8th input field
    if (inputField2) {
        var inputValue2 = inputField2.value;
        if (inputValue2 && inputValue2.includes(',')) {
            var parts = inputValue2.split(',');
            if (parts.length > 1) {
                var discountAm = parseFloat(parts[1]);
                if (!isNaN(discountAm)) {
                    totalDiscountAmount += discountAm;
                } else {
                    console.error("Invalid CGST value: " + parts[1]);
                }
            } 
        } 
    } 
					}
						
				}
				
				bindAllCalculation();
				
				if(paymentStatus =='' && paymentStatus ==null || paymentStatus == undefined){
								
				}else{
					if(paymentStatus=='return'){
						$(".conLeft :input").attr("disabled", true);						
						document.getElementById('conMiddle').style.pointerEvents = 'none';
						document.getElementById('conRight').style.pointerEvents = 'none';
						$(".retChk :input").attr("disabled", false);						 
						$('.close').css({pointerEvents: "none"})
						for(i=0;i<liList.length;i++){	
					console.log('disabled')						
					console.log(liList[i].getElementsByTagName('input')[3])						
							liList[i].getElementsByTagName('input')[3].disabled=false;							
							//liList[i].getElementsByTagName('input')[4].disabled=false;							
							//liList[i].getElementsByTagName('input')[4].readOnly=true;							
							//liList[i].nextElementSibling.name=('itemId'+''+(i+1));
							}
					}else if(paymentStatus=='cancelBill'){
						document.getElementById('container').style.pointerEvents = 'none';
					}else{
						document.getElementById('container').style.pointerEvents = 'pointer';
					}
					
					//$("#conRight").off('click');
					
				}
				
			}
			function getAllReturnCalulatedValue(){
				netRefundAmount=0;
				refundAmount=0;
				refundCgstAmout=0;
				refundSgstAmout=0;
				refundDiscountAmount=0;
				for(i=0;i<liList.length;i++){
						if(liList[i].getElementsByClassName('retChk')[0].children[0].value == 'yes'){
							refundAmount=parseFloat(refundAmount)+parseFloat(liList[i].getElementsByClassName('hidBillamtt')[0].value);
							refundCgstAmout=parseFloat(refundCgstAmout)+parseFloat(document.getElementById(liList[i].id).getElementsByTagName('input')[7].value.split(',')[1]);
							refundSgstAmout=parseFloat(refundSgstAmout)+parseFloat(document.getElementById(liList[i].id).getElementsByTagName('input')[8].value.split(',')[1]);
							refundDiscountAmount=parseFloat(refundDiscountAmount)+parseFloat(document.getElementById(liList[i].id).getElementsByTagName('input')[9].value);
							
						}
				}
				netRefundAmount=Math.round(((parseFloat(refundAmount)-parseFloat(refundDiscountAmount))-refundCgstAmout-refundSgstAmout)*100)/100;
				//alert(refundAmount+'--'+refundCgstAmout+'--'+refundSgstAmout+'--'+refundDiscountAmount+'--'+netRefundAmount)
				//bindAllCalculation();
				deductDiscount()
			}
			function deductDiscount(){
				
				document.getElementById('totAmt').value=Math.round((netAmount-netRefundAmount)*100)/100;	
				document.getElementById('totAmtBold').innerHTML=Math.round((netAmount-netRefundAmount)*100)/100;
				
				document.getElementById('cgstAmt').value=(totalCgstAmout-refundCgstAmout).toFixed(2);
				document.getElementById('cgstAmtBold').innerHTML=(totalCgstAmout-refundCgstAmout).toFixed(2);
				
				document.getElementById('sgstAmt').value=(totalSgstAmout-refundSgstAmout).toFixed(2);
				document.getElementById('sgstAmtBold').innerHTML=(totalSgstAmout-refundSgstAmout).toFixed(2);
				
				document.getElementById('grandTotAmt').value=Math.floor((totalAmount-refundAmount+refundDiscountAmount)*100)/100;
				document.getElementById('grandTotAmtBold').innerHTML=Math.floor((totalAmount-refundAmount+refundDiscountAmount)*100)/100;
				
				document.getElementById('disAmt').value=(totalDiscountAmount-refundDiscountAmount).toFixed(2);
				document.getElementById('disAmtBold').innerHTML=(totalDiscountAmount-refundDiscountAmount).toFixed(2);
				
				document.getElementById('refundAmt').value=(refundAmount-refundDiscountAmount).toFixed(2);
				document.getElementById('refundAmtBold').innerHTML=(refundAmount-refundDiscountAmount).toFixed(2);
			}
			function bindAllCalculation(){
					totalAmount= (totalAmount-totalDiscountAmount)//+refundDiscountAmount;
					cgstAmount=parseFloat(totalAmount)*(cgstPer/100);
					sgstAmount=parseFloat(totalAmount)*(sgstper/100);
					console.log((parseFloat(cgstAmount)));
					console.log((parseFloat(totalAmount)-totalCgstAmout-totalSgstAmout));
					//alert((Math.round((parseFloat(totalAmount)-(totalCgstAmout)-(totalSgstAmout))*100)/100)+'--'+netRefundAmount);
					netAmount=(Math.round((parseFloat(totalAmount)-(totalCgstAmout)-(totalSgstAmout))*100)/100)//-parseFloat(netRefundAmount);
					document.getElementById('totAmt').value=Math.round(netAmount*100)/100//.toFixed(2);		
					document.getElementById('totAmtBold').innerHTML=Math.round(netAmount*100)/100//.toFixed(2);
					
					document.getElementById('cgstAmt').value=(totalCgstAmout-refundCgstAmout).toFixed(2);
					document.getElementById('cgstAmtBold').innerHTML=(totalCgstAmout-refundCgstAmout).toFixed(2);
					
					document.getElementById('sgstAmt').value=(totalSgstAmout-refundSgstAmout).toFixed(2);
					document.getElementById('sgstAmtBold').innerHTML=(totalSgstAmout-refundSgstAmout).toFixed(2);
					
					document.getElementById('grandTotAmt').value=Math.floor((totalAmount-refundAmount)*100)/100;
					document.getElementById('grandTotAmtBold').innerHTML=Math.floor((totalAmount-refundAmount)*100)/100;
					
					document.getElementById('disAmt').value=(totalDiscountAmount-refundDiscountAmount).toFixed(2);;
					document.getElementById('disAmtBold').innerHTML=(totalDiscountAmount-refundDiscountAmount).toFixed(2);;
					if(paymentStatus=='return'){
						document.getElementById('refundAmt').value=(refundAmount-refundDiscountAmount).toFixed(2);
						document.getElementById('refundAmtBold').innerHTML=(refundAmount-refundDiscountAmount).toFixed(2);
					}
				}
					function paymentMode(val){
                                if(val=='cash'){
                                    document.getElementById('cardDetails').style.display='none';
                                    document.getElementById('credit').style.display='none';
                                }else if(val=='card'){
                                	document.getElementById('cardDetails').style.display='block';
									document.getElementById('credit').style.display='none';
                                }else if(val='credit'){
									document.getElementById('cardDetails').style.display='none';
									document.getElementById('credit').style.display='block';
								} 
                        }
						
		function enableDiscount(){
			discount=0;
			document.getElementById('discountPer').value=0;
			document.getElementById('discountPerRow').style.display='block';
			all=document.getElementsByTagName('input')
			for (i = 0; i < all.length; i++) {
					all[i].disabled = true;
				}
			paymentbtns=document.getElementById('footer').getElementsByClassName('btn');
			for (i = 0; i < paymentbtns.length; i++) {
					paymentbtns[i].disabled = false;
				}
			billAmountRadio=document.getElementById('billAmount').getElementsByTagName('input');
			for (i = 0; i < billAmountRadio.length; i++) {
					billAmountRadio[i].disabled = false;
				}
		}
		function cancelDiscount(){
			all=document.getElementsByTagName('input')
			for (i = 0; i < all.length; i++) {
					all[i].disabled = false;
				}
			document.getElementById('discountPer').value=0;
			document.getElementById('discountPerRow').style.display='none';
			addDiscountPer(0);
		}
		
		</script>
</html>