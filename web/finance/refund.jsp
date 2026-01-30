<%@page import="com.cgsl.neura.bean.MultiModePaymentDetailsTbl"%>
<%@page import="java.util.Iterator"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import	=	"java.util.Hashtable"%>
<%@page import	=	"java.util.ArrayList"%>
<%@page import	=	"java.text.SimpleDateFormat"%>
<%@page import	=	"com.cgsl.neura.utility.Utility"%>    
<%@page import	=	"com.cgsl.neura.bean.PatientPaymentHeaderTbl"%>  
<%@page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<% Utility util = 	Utility.getInstance(); %>
<%-- <jsp:useBean id="form1" class="com.cgsl.neura.bean.PaymentDetailsTbl" scope="page" /> --%>
<jsp:useBean id="form1" class="com.cgsl.neura.bean.PatientPaymentHeaderTbl" scope="page" />
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
<script>
		function dynamicCal(iteration) {
			$('#chequeDate'+iteration).datepicker({ 
				minDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true
			});
		}
		$(function(){
			$(function() {
			   $('#date').datepicker({dateFormat: 'dd/mm/yy',minDate:0});
			});
			$('#chequeDate2').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
			});
		});
		$(function(){
			$(function() {
			   $('#cdate').datepicker({dateFormat: 'dd/mm/yy',minDate:0});
			});
		});
	<%	TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);%>
	
	function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
		document.insertForm.dispatch.value=target;
	}
	function setNetValue() {
		var rfVal 	= 	document.getElementById('refund').value;
		var amtPaid =  	document.getElementById('amtPaid').value; 
		var netVal 	= 	parseInt(amtPaid)-parseInt(rfVal);
	}	
	function WithoutLogoPrint(){
		$('#receiptNo').removeClass("validate[required]");
		$('#refund').removeClass("validate[required,custom[amount],max[]]");
		$('#authorisedBy').removeClass("validate[required]");
		$('#remarks').removeClass("validate[required]");
		$('#amt2').removeClass("validate[required]");
		<%if(request.getAttribute("refundPrint")!=null && !request.getAttribute("refundPrint").equals("")){
				String recId	=	request.getAttribute("refundPrint").toString();%>
				printWithoutFile('<%=recId%>');
		<%}%>
	}
	function printWithoutFile(receiptId){
			 window.open("Prints/"+receiptId+"withoutLogo.pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			 window.focus();
		}
	$(document).ready(function (){
		var outStanding = 0.00;
		var refundAmount = 0.00;
		var discountAmnt = 0.00;
		var newOutStanding = 0.00;
		var billNumber	=0.00;
		var authorisedDiscountAmount = 0.00;
		
		//added code by uday for OPD Refund
		<% if(request.getAttribute("outStanding")!= null){ %>
		outStanding = <%=request.getAttribute("outStanding")%>
		document.getElementById("outStanding").value = parseFloat(outStanding);
		<% } %>
		
		//for refund amount
		<% if(request.getAttribute("refundAmount")!= null){ %>
		refundAmount = <%=request.getAttribute("refundAmount")%> 
		document.getElementById("refund").value = parseFloat(refundAmount);
		<% } %>
		
		<% if(request.getAttribute("discountAmount")!= null){ %>
		discountAmnt = <%=request.getAttribute("discountAmount")%>
		document.getElementById("discount").value = parseFloat(discountAmnt);
		<% } %>
		
		//for authorisedDiscountAmount
		<% if(request.getAttribute("authorisedDiscountAmount")!= null){ %>
		authorisedDiscountAmount = <%=request.getAttribute("authorisedDiscountAmount")%>
		document.getElementById("authorisedDiscountAmount").value = parseFloat(authorisedDiscountAmount);
		<% } %>
		
		//code for new Refund Value
		<% if(request.getAttribute("newOutStanding")!= null){ %>
		newOutStanding = <%=request.getAttribute("newOutStanding")%>
		document.getElementById("newOutStanding").value = parseFloat(newOutStanding);
		<% } %>
		//Added for refundPrint
		<% if(request.getAttribute("refundPrint")!= null){
		String billId	=	request.getAttribute("refundPrint").toString();%>
				printFile('<%=billId%>');
		<% } %>
		
			//Modified alert by Anil Kumar.T
		<% 	if(request.getAttribute("Message")!=null){
				  String msg = (String)request.getAttribute("Message");%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Refund', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
				// displayMessage1('<%=msg%>','<%=msg%>');				   
		<%	}%>
			var k = $("#insertForm").validationEngine(); 
			<%try {
		  ArrayList bannerlist = null;
		  if(request.getAttribute("Banner") != null) {
			   String str = request.getAttribute("Banner").toString();
			   javax.servlet.http.HttpSession sess = request.getSession(false);
			   if(sess.getAttribute("BannerList") != null) {
					bannerlist = (ArrayList) sess.getAttribute("BannerList");
					if(str.equalsIgnoreCase("patientpayment") && bannerlist.size() > 0) { %>
						
				  <%}
				}
			}
		} catch (Exception ex) { ex.printStackTrace(); } %>
		 <%double discAmt      = 0.00;
		   double cancldServPrice = 0.00;
		   double amt_paid = 0.00;	
		   double refundAmt=0.00;
		   ArrayList list = new ArrayList();
			if(request.getAttribute("canceldServiceInfo") != null) {
				list	=	(ArrayList)request.getAttribute("canceldServiceInfo");
				if(list!=null && list.size()>0){}
			}%>
		  document.getElementById('refund').value=parseFloat(refundAmount).toFixed(2);
		  document.getElementById('amt2').value=parseFloat(refundAmount).toFixed(2);
		<%  if(request.getAttribute("FormBean") != null) {
				form1	=	(PatientPaymentHeaderTbl)request.getAttribute("FormBean");		
				if(form1 != null){%>  
					document.getElementById('receiptNo').value='<%=form1.getBillNo()%>';
					document.getElementById('patientId').value='<%=form1.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById('episodeId').value='<%=form1.getEpisodeDetailsTbl().getEpisodeId()%>';
					document.getElementById('billNo').value='<%=form1.getBillNo()%>';
					document.getElementById('patientName').value='<%=form1.getPatientDetailsTbl().getFirstName()%>';
					document.getElementById('totAmount').value='<%=df.format(form1.getTotalBillAmount())%>';
		<%			amt_paid = form1.getAmountReceived();%>	  
					document.getElementById('amtPaid').value='<%=df.format(form1.getAmountReceived())%>';
		<%		}
			}
			if(request.getAttribute("displayStatus")!=null && !request.getAttribute("displayStatus").equals("")){%>
				document.getElementById('refundType').value='<%=request.getAttribute("displayStatus")%>';
				<%if(request.getAttribute("displayStatus").equals("CurrentDate")){%>
				document.getElementById('paymentDetailsCurrentDate').style.display="table";
				document.getElementById('amt2').value=document.getElementById('refund').value;					
				<%}else if(request.getAttribute("displayStatus").equals("CurrentDateMultiMode")){%>
					document.getElementById('paymentDetailsCurrentDateMultiMode').style.display="table";
				<%}else if(request.getAttribute("displayStatus").equals("OtherDate")){%>
						document.getElementById('paymentDetailsOtherDate').style.display="table";
						document.getElementById('amt2').value=document.getElementById('refund').value;
				<%}	
			}%>
		}); 
		$('#receiptNo').live('click', function (event) {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#receiptNo" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=getPaymentDetails",
				open: function(event, ui) {
				$(this).autocomplete("widget").css({
					"width": 400,
					"max-height":'300px',
					"overflow-y": 'auto',
					"overflow-x": 'hidden'
				});					
				},
				select: function( event, ui ) {
					$(" #receiptNo ").val( ui.item.receiptId );
					document.getElementById("receiptNo").readOnly=true;
					$(" #patId ").val( ui.item.id );
					document.getElementById("patId").readOnly=true;
					$(" #epiId ").val( ui.item.episodeId );
					document.getElementById("epiId").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					//Added By Ashok
					if(ui.item==null && !$(this).val()){
						document.getElementById("receiptNo").value='';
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
				.append( "<a>" + item.id +"-"+item.episodeId+"-"+item.receiptId+ "</a>" )
				.appendTo( ul );
				
			};	
		});
		function checkMandatory(str){
			$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
			if(str == "save"){
				var target	=	'RefundSave';
				var refund		=	parseFloat(document.getElementById("refund").value);
				var tbl = document.getElementById('paymentTbl');
				var lastRow = tbl.rows.length;
				var amt=0.00;
				for(var i=2;i<lastRow;i++){
					if(document.getElementById("amt"+i).value !=''){
						amt	=	amt	+	parseFloat(document.getElementById("amt"+i).value);
					}	
				}
				if(amt > refund){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Refund', 
						message:  'Can not give more than Refund Amount', 
						timeout:   2000 
					});
					return false;
				}
				document.insertForm.dispatch.value=target;
			}else{
				$('#refund').removeClass("validate[required,custom[amount],max[]]");
				$('#authorisedBy').removeClass("validate[required]");
				$('#remarks').removeClass("validate[required]");
				$('#amt2').removeClass("validate[required]");
			}
		};
		
		function paymentModeSelectInitial(){
			if(document.getElementById("paymentMode2").value=='1001'){
				document.getElementById("amt2").style.display="table";
				document.getElementById("holderName2").style.display="none";
				document.getElementById("cardNumber2").style.display="none";
				document.getElementById("bank2").style.display="none";
				document.getElementById("branchName").style.display="none";
				document.getElementById("ifscCode").style.display="none";
				document.getElementById("cardType2").style.display="none";
				document.getElementById("batchNo2").style.display="none";
				document.getElementById("approvalNo2").style.display="none";
				document.getElementById("tid2").style.display="none";
				document.getElementById("chequeDate2").style.display="table";
				document.getElementById("chequeNeftRno2").style.display="none";
				document.getElementById("remarks2").style.display="table";
			}else if(document.getElementById("paymentMode2").value=='1002' || document.getElementById("paymentMode2").value=='1003'){
				document.getElementById("amt2").style.display="table";
				document.getElementById("holderName2").style.display="table";
				document.getElementById("cardNumber2").style.display="table";
				document.getElementById("bank2").style.display="table";
				document.getElementById("branchName").style.display="none";
				document.getElementById("ifscCode").style.display="none";
				document.getElementById("cardType2").style.display="table";
				document.getElementById("batchNo2").style.display="table";
				document.getElementById("approvalNo2").style.display="table";
				document.getElementById("tid2").style.display="table";
				document.getElementById("chequeDate2").style.display="table";
				document.getElementById("chequeNeftRno2").style.display="none";
				document.getElementById("remarks2").style.display="table";
			}else if(document.getElementById("paymentMode2").value=='1004' || document.getElementById("paymentMode2").value=='1005'){
				document.getElementById("amt2").style.display="table";
				document.getElementById("holderName2").style.display="none";
				document.getElementById("cardNumber2").style.display="none";
				document.getElementById("bank2").style.display="table";
				document.getElementById("branchName").style.display="none";
				document.getElementById("ifscCode").style.display="none";
				document.getElementById("cardType2").style.display="none";
				document.getElementById("batchNo2").style.display="none";
				document.getElementById("approvalNo2").style.display="none";
				document.getElementById("tid2").style.display="none";
				document.getElementById("chequeDate2").style.display="table";
				document.getElementById("chequeNeftRno2").style.display="table";
				document.getElementById("remarks2").style.display="table";
			}else if(document.getElementById("paymentMode2").value=='1006' ){
				document.getElementById("amt2").style.display="table";
				document.getElementById("holderName2").style.display="table";
				document.getElementById("cardNumber2").style.display="table";
				document.getElementById("bank2").style.display="table";
				document.getElementById("branchName").style.display="table";
				document.getElementById("ifscCode").style.display="table";
				document.getElementById("batchNo2").style.display="table";
				document.getElementById("approvalNo2").style.display="none";
				document.getElementById("tid2").style.display="none";
				document.getElementById("chequeDate2").style.display="table";
				document.getElementById("chequeNeftRno2").style.display="none";
				document.getElementById("remarks2").style.display="table";
			}else{
				document.getElementById("amt2").style.display="table";
				document.getElementById("holderName2").style.display="none";
				document.getElementById("cardNumber2").style.display="none";
				document.getElementById("bank2").style.display="none";
				document.getElementById("branchName").style.display="none";
				document.getElementById("ifscCode").style.display="none";
				document.getElementById("cardType2").style.display="none";
				document.getElementById("batchNo2").style.display="none";
				document.getElementById("approvalNo2").style.display="none";
				document.getElementById("tid2").style.display="none";
				document.getElementById("chequeDate2").style.display="none";
				document.getElementById("chequeNeftRno2").style.display="none";
				document.getElementById("remarks2").style.display="table";
			}		
		}
		//Added for refundPrint by venky
		function printFile(billId){
			wind = window.open("Prints/"+billId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind.window.focus();
		}
		function changeMandotory(value){
			if(value==1002 || value==1006){	
				$('#remarks2').toggleClass("validate[optional]");
			}else{
				$('#remarks2').addClass("validate[optional]");
			}
			if(value==1004 || value==1005){
				$('#amt2').addClass("validate[required,custom[amount]]");
				$('#holderName2').addClass("validate[optional,custom[onlyLetterSp]]");
				$('#cardNumber2').addClass("validate[optional, custom[onlyNumbers,maxSize[16]]]");
				$('#bank2').addClass("validate[optional]");
				$('#cardType2').addClass("validate[optional]");
				$('#batchNo2').addClass("validate[optional]");
				$('#approvalNo2').addClass("validate[optional]");
				$('#chequeDate2').addClass("validate[required,text-input datepicker]");
				$('#chequeNeftRno2').addClass("validate[required,maxSize[9]]");
				$('#tid2').removeClass("validate[optional, custom[onlyNumbers,minSize[3],maxSize[10]]]");
			}else if(value==1002 || value==1003 ){
				$('#amt2').addClass("validate[required,custom[amount]]");
				$('#holderName2').addClass("validate[optional,custom[onlyLetterSp]]");
				$('#cardNumber2').addClass("validate[optional, custom[onlyNumbers,maxSize[16]]]");
				$('#bank2').addClass("validate[optional]");
				$('#cardType2').addClass("validate[optional]");
				$('#batchNo2').addClass("validate[optional]");
				$('#approvalNo2').addClass("validate[required],custom[onlyNumbers,minSize[1],maxSize[10]]]");
				$('#chequeDate2').addClass("validate[required, text-input datepicker]");
				$('#chequeNeftRno2').addClass("validate[optional]");
				$('#remove').addClass("validate[optional]");
				$('#tid2').addClass("validate[required, custom[onlyNumbers,minSize[3],maxSize[5]]]");
			}else if(value==1006 ){
				$('#amt2').addClass("validate[required,custom[amount]]");
				$('#holderName2').addClass("validate[required,custom[onlyLetterSp]]");
				$('#cardNumber2').addClass("validate[required, custom[onlyNumbers,maxSize[16]]]");
				$('#bank2').addClass("validate[required]");
			    $('#branchName').addClass("validate[required,custom[onlyLetterSp]]");
				$('#ifscCode').addClass("validate[required]");
				$('#cardType2').addClass("validate[optional]");
				$('#batchNo2').addClass("validate[optional]");
				$('#approvalNo2').addClass("validate[optional],custom[onlyNumbers,minSize[1],maxSize[10]]]");
				$('#chequeDate2').addClass("validate[required, text-input datepicker]");
				$('#chequeNeftRno2').addClass("validate[optional]");
				$('#remove').addClass("validate[optional]");
				$('#tid2').addClass("validate[optional, custom[onlyNumbers,minSize[3],maxSize[5]]]");
			}
			else if(value==1001 || 1007){
				$('#amt2').addClass("validate[required,custom[amount]]");
			}
		}
		
		function paymentModeSelect(value,iteration){
			if(document.getElementById("paymentMode"+iteration).value=='1001'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("branchName"+iteration).style.display="none";
				document.getElementById("ifscCode"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="table"; 
				document.getElementById("rowDel"+iteration).style.display="table";
			}else if(document.getElementById("paymentMode"+iteration).value=='1002' || document.getElementById("paymentMode"+iteration).value=='1003'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="table";
				document.getElementById("cardNumber"+iteration).style.display="table";
				document.getElementById("bank"+iteration).style.display="table";
				document.getElementById("branchName"+iteration).style.display="none";
				document.getElementById("ifscCode"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="table";
				document.getElementById("batchNo"+iteration).style.display="table";
				document.getElementById("approvalNo"+iteration).style.display="table";
				document.getElementById("tid"+iteration).style.display="table";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="table"; 
				document.getElementById("rowDel"+iteration).style.display="table";
			}else if(document.getElementById("paymentMode"+iteration).value=='1004' || document.getElementById("paymentMode"+iteration).value=='1005'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="table";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="table";
				document.getElementById("remarks"+iteration).style.display="table";
				document.getElementById("rowDel"+iteration).style.display="table";
			}else{
				document.getElementById("amt"+iteration).style.display="none";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="none";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="none";
				document.getElementById("rowDel"+iteration).style.display="table";
			}
		}
		
		function amountBalance(value,iteration){
			var tbl = document.getElementById('paymentTbl');
			var lastRow = tbl.rows.length;
			var amt=0.00;
			for(var i=3;i<lastRow;i++){
				if(document.getElementById("amt"+i).value !=''){
					amt	=	amt	+	parseFloat(document.getElementById("amt"+i).value);
				}	
			}
			var payingAmt	=	parseFloat(document.getElementById("refund").value);
			var remain		=	payingAmt	-	amt;
			if(remain >0){
				document.getElementById("amt2").value	=	remain;
			}else{
				document.getElementById("amt2").value	=	0.00;
			}
			
		}
		// Added by Anil Kumar.s to restrict multiple windows from opening.
		var refundWindow = null;
		function openRefundWindow(event, url) {
        event.preventDefault(); 
        if (refundWindow && !refundWindow.closed) {
            refundWindow.focus(); 
        } else {
            refundWindow = window.open(url, 'RefundWindow', 'width=300,height=300');
        }
		}
		
	// Added by Anil Kumar.s  for  default saving
	document.addEventListener("keydown", function(event) {
    if (event.key === "Enter") {
        event.preventDefault(); 
        return false;
    }
});	
		
		
</script>
<body>
	<div id="content">            
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>OPD Refund</h3>    
			</div>
			<form name="insertForm" id="insertForm" action="refundAction.do" method="post">
				<table width="100%" border="0">
					<tr>
						<td colspan="2">
							<table width="95%" >
								<tbody>		
									<tr >
										<td width="12%"></td>
										<td width="12%" align="right">Bill No.<span class="mandatory">*</span></td>
										<td width="30%" colspan="4">
											<input type="text" class="input_field_medium validate[required]" id="receiptNo" maxlength="15"  name="receiptNo" value="" />
											<span class="tblFooters"><input name="fetch" type="submit" value="Search" id="fetch" onclick="set('esearch');return checkMandatory('search')"/> </span>
										</td>
									</tr>
									<tr >
										<td width="12%" align=right>Patient ID</td>
										<td width="30%">
											<input type="text" class="input_field_medium " id="patientId"   name="patientId" readonly="readonly"  /> 
										</td>
										<td width="17%" align=right>Episode ID</td>
										<td width="12%" ><input type="text" class="input_field_medium" id="episodeId" readonly="readonly" name="episodeId" /></td>
										<td width="9%" align=right>Bill No.</td>
										<td width="20%" ><input type="text" class="input_field_medium" id="billNo" name="billNo" readonly="readonly" />         
										</td>
									</tr>
									<tr>
										<td align=right width="12%">Patient Name </td>
										<td width="30%">        
											<input type="text" class="input_field_medium" id="patientName" readonly="readonly"  name="patientName" />          
										</td>
										<%  String age     = "";
											SimpleDateFormat sdf=new SimpleDateFormat(util.getDateFormat());
											if(request.getAttribute("FormBean")!=null) { 
												if(form1.getPatientDetailsTbl().getDob()!=null){
													age=util.convertDatetoAge(sdf.format(form1.getPatientDetailsTbl().getDob())); 
												}
											} %>
										<td align=right width="17%">Age</td>
										<td width="12%"><input type="text" class="input_field_medium" id="age" readonly="readonly"  name="age" value="<%=age%>"/>
											<input type="hidden" id="dateofBirth" name="dateofBirth"/>
											<input type="hidden" id="servicerender" name="servicerender" value=""/>
										</td>
										<td align=right width="9%">Gender</td>
										<td width="20%"><input type="text" class="input_field_medium" id="gender" readonly="readonly"  name="gender" value="<%if(request.getAttribute("FormBean")!=null) { %><%=form1.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%><% } %>"/></td>
									</tr>
									<tr>
										<td align=right>Address</td>
										<td width="30%" rowspan="3">
										<% 
											String hsno="";
											String street="";
											String city="";
											if(form1.getPatientDetailsTbl()!=null && form1.getPatientDetailsTbl().getCorrHsno()!=null && !form1.getPatientDetailsTbl().getCorrHsno().equals("")){
												hsno	=	form1.getPatientDetailsTbl().getCorrHsno();
											}
											if(form1.getPatientDetailsTbl()!=null && form1.getPatientDetailsTbl().getCorrStreet()!=null && !form1.getPatientDetailsTbl().getCorrStreet().equals("")){
												street	=	form1.getPatientDetailsTbl().getCorrStreet();
											}
											if(form1.getPatientDetailsTbl()!=null && form1.getPatientDetailsTbl().getCorrCity()!=null && !form1.getPatientDetailsTbl().getCorrCity().equals("")){
												city	=	form1.getPatientDetailsTbl().getCorrCity();
											}
										%>
										<textarea name="address" id="address" class="input_field_color" readonly="readonly" cols="16" readonly="readonly" rows="3"><%=hsno+"\n"+street+"\n"+city%></textarea>           
										</td>
										<td align=right width="17%">Ref. Doctor</td>
										<% String refDoc="";
										 if(request.getAttribute("FormBean") != null) {
				                         form1	=	(PatientPaymentHeaderTbl)request.getAttribute("FormBean");	
										 if(form1.getEpisodeDetailsTbl().getRefDoctor()!=null){
						                 if(form1.getEpisodeDetailsTbl().getMasterReferralSourceTbl()!=null && form1.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceId()==1004){
						                refDoc=form1.getEpisodeDetailsTbl().getRefDoctor();
										System.out.println(refDoc);
					                    }else{
					                    }
										}
				                       	}%>
										<td width="12%"><input type="text" class="input_field_medium" id="refDoctor" readonly="readonly"  name="refDoctor" value="<%=refDoc%>"/></td>
										
										<td align=right width="9%">Ref. Hospital</td>
										<td width="20%"><input type="text" class="input_field_medium" id="refHospital" readonly="readonly"   name="refHospital" value="<%if(request.getAttribute("FormBean")!=null && form1.getEpisodeDetailsTbl().getRefHospital() != null){ %><%=form1.getEpisodeDetailsTbl().getRefHospital()%><%} %>"/>
										<input type="hidden" id="episodeType" name="episodeType" value="<%if(request.getAttribute("FormBean")!=null){ %><%=form1.getEpisodeDetailsTbl().getEpisodeType()%><%} else { %> <%} %>"/></td>
									</tr>
									<tr >
										<td></td>
										<td width="12%" height="27" align=right>Consulting Dr.</td>
										<td >
											<%if(form1 != null){%>
											<input type="text" class="input_field_medium" id="consultingDr" readonly="readonly"  name="consultingDr" value="<%if(request.getAttribute("FormBean")!=null && form1.getEpisodeDetailsTbl().getEmpDetailsTbl() != null){ %><%=form1.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()%><%} %>"/>
											<%}else{ %>
											<input type="text" class="input_field_medium" id="consultingDr" readonly="readonly"  name="consultingDr" value=""/>
											<%}%>
										</td> 
										<td align=right>Payer-Plan</td>
										<%	if(request.getAttribute("FormBean")!=null){ 
												if(!(form1.getPatientDetailsTbl().getPatientId()).equalsIgnoreCase("") && form1.getPatientDetailsTbl().getPatientId() != null) {
													Hashtable ht = util.getTPAListpayer(form1.getPatientDetailsTbl().getPatientId(),form1.getEpisodeDetailsTbl().getEpisodeId());
													ArrayList listOfIds =(ArrayList)ht.get("Ids");
													String id=""; String desc="";
													int j=listOfIds.size();
													if(listOfIds!=null){%>		
													<td>
												<%		for(int i=0;i<listOfIds.size();i++){
															id 		= 	listOfIds.get(i).toString();
															desc 	= 	ht.get(id).toString(); 
															if(i ==0){				%>
																<input type="text" class="input_field_medium" id="payerPlan" readonly="readonly"  name="payerPlan" value="<%=desc%>"/>
																 
												<%			} else { %>
																<input type="text" class="input_field_medium" id="payerPlan" readonly="readonly"  name="payerPlan" value="<%=desc%>"/>
																
												<%			} 
														}	%>
													</td> 
												<%	} 
												}
											}%> 
											
										<td></td>
									</tr>        
								</tbody>
							</table>
						</td>
					</tr>  
				</table>    
				<table  id="bill" width="100%">
					<thead>
						<tr>
							<td colspan="10" id=th1 align="left"><fieldset class="step"><legend>Particulars</legend></fieldset></td>
						</tr>
					</thead>
					<tr >
						<td width="23%" align="right">Total Amount</td>
						<td width="77%"><input type="text" style="direction:RTL;" class="input_field_medium amt" name="totAmount" id="totAmount"  readOnly/></td>
					</tr>
					<tr>
						<td align="right">Total Discount</td>
						<td><input type = "text" style="direction:RTL;" class="input_field_medium amt" name="discount" id="discount"  readOnly/></td>
					</tr>
					<!-- Authorised Discount Amount -->
					<tr>
						<td align="right">Authorized Discount Amount</td>
						<td><input type = "text" style="direction:RTL;" class="input_field_medium amt" name="authorisedDiscountAmount" id="authorisedDiscountAmount"  readOnly/></td>
					</tr>
					<tr >
						<td align="right">Amount Paid</td>
						<td><input type="text" style="direction:RTL;" class="input_field_medium amt" name="amtPaid" id="amtPaid"  readOnly/></td>
					</tr>
					<tr >
						<td align="right">Outstanding Amount</td>
						<td><input type="text" style="direction:RTL;" class="input_field_medium amt" name="outStanding" id="outStanding"  readOnly/></td>
					</tr>
					
					<tr >
						<td align="right">Outstanding Amount After Refund Given</td>
						<td><input type="text" style="direction:RTL;" class="input_field_medium amt" name="newOutStanding" id="newOutStanding"  readOnly/></td>
					</tr>
					
					<tr >
						<td align="right">Refund<span class="mandatory">*</span></td>
						<td><input type = "text" style="direction:RTL;" readonly class="input_field_medium  amt validate[required,custom[amount],max[<%if(form1 !=null){ %><%=form1.getAmountReceived()%><%} %>]]" name="refund" id="refund" value="0.00"/> <!-- onblur="setNetValue()" -->
						<a href="#serviceInfo" onclick="openRefundWindow(event, 'refundAction.do?dispatch=getCanceldServiceInfo&receiptNo=<%=request.getParameter("receiptNo")%>')">Cancelled Services Info</a>
					</tr>
					<tr>
						<td align="right">Authorized By<span class="mandatory">*</span></td>
						<td><select name="authorisedBy" id="authorisedBy" class="input_field_mdropdown validate[required]">
							<option value="" >select</option>
							<option value="frontOffice">Front Office Executive</option>
							<option value="Directors" >Directors</option>
							<option value="RMO" >RMO</option>							  										 
							</select>
						</td>
					</tr>
					<tr>
						<td align="right">Remarks<span class="mandatory">*</span></td>
						<td colspan="3"><textarea style="border: outset;overflow:auto;" class="input_field_medium validate[required]"  name="remarks" id="remarks" rows="3" cols="40"></textarea></td>
					</tr>
					<tr>
						<td colspan="6">
							<table width="100%" border="0" id="paymentTbl">
								<tr align="center" width="100%">
									<td colspan="11" align="left"><fieldset class="step"><legend>Payment Details</legend></fieldset></td>
								</tr>
								<tr class="hder">
									<td width="12%">Payment Mode<span class="mandatory">*</span></td>
									<td width="5%">Amount<span class="mandatory">*</span></td>
									<td width="12%">Card/AC Holder Name</td>
									<td width="12%">Card/AC Number</td>
									<td width="8%">Bank</td>
									<td width="8%">Branch Name</td>
									<td width="8%">IFSC Code</td>
									<td width="8%">Card Type</td>
									<td width="8%">Batch/Customer Number</td>
									<td width="8%">Invoice No.<span class="mandatory">*</span></td>
									<td width="8%" class="invoice">TID<span class="mandatory">*</span></td>
									<td width="8%" >Date</td>
									<td width="8%">Cheque/NEFT R.No<span class="mandatory">*</span></td>
									<td width="8%"class="amd">Remarks</td>
									<!--<td width="8%">Delete</td>-->
								</tr>
								<tr>
									<td align="center">
										<select name="paymentMode2" id="paymentMode2" onChange="paymentModeSelectInitial();changeMandotory(this.value);" class="input_field_mdropdown validate[required]">
											<option  value="" >Select</option>
												<% try{
													 Hashtable ht			=	util.getPaymentModeList() ;
													 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
													 Integer id				=	0;
													 String desc			=	"";
													 for(int i=0;i<listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if(desc.equalsIgnoreCase("cash") ){%>
															<option value="<%=id%>"  selected="selected"> <%=desc%></option>
														<%}else if(desc.equalsIgnoreCase("") || desc.equalsIgnoreCase("cheque")){%>
															 <option value="<%=id%>" > <%=desc%></option> 
														<%}
														else if(desc.equalsIgnoreCase("online") || desc.equalsIgnoreCase("online")){%>
															 <option value="<%=id%>" > <%=desc%></option> 
														<%}
														%>
															
												  <% }	
												}catch(Exception ex){
													ex.printStackTrace();
												} %>	
										</select>
									</td>
									<td align="center"><input type="text" maxlength="10" name="amt2" id="amt2" style="direction:RTL;"   value="" style="display:table"/></td>
									<td align="center"><input type="text" maxlength="10" name="holderName2" id="holderName2"  style="display:none"/></td>
									<td align="center"><input type="text" name="cardNumber2" id="cardNumber2"  style="display:none"/></td>
									<td align="center"><select id="bank2" name="bank2"  style="display:none">
											<option value="" >Select</option>
											<%
											try {
												Hashtable ht = util.getBankList();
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
									</td>
									<td align="center"><input type="text"  name="branchName" id="branchName"  style="display:none"/></td>
									<td align="center"><input type="text" name="ifscCode" id="ifscCode"  style="display:none"/></td>
									<td align="center">
										<select id="cardType2" name="cardType2"  style="display:none">
											<option value="" >Select</option>
											<option value="VISA" >VISA Card</option>
											<option value="VISAELECTRON" >VISA ELECTRON</option>
											<option value="MASTERCARD" >MASTER CARD</option>
											<option value="MAESTRO" >MAESTRO</option>
											<option value="CIRRUS">CIRRUS</option>
											<option value="AMERICANEXPRESS">AMERICAN EXPRESS</option>
										</select>
									</td>
									<td align="center"><input type="text" name="batchNo2" id="batchNo2"  style="display:none"/></td>
									<td align="center"><input type="text" name="approvalNo2" id="approvalNo2" class="input_field_medium validate[required, custom[onlyNumbers,minSize[1]]]" style="display:none"/></td>
									<td align="center"><input type="text" name="tid2" id="tid2" class="input_field_medium validate[required, custom[onlyNumbers,minSize[3]]]" style="display:none"/></td>
									<td align="center"><input type="text" name="chequeDate2" id="chequeDate2" placeholder="DD/MM/YYYY" size="7"  readOnly> </td>										
									<td align="center"><input type="text" name="chequeNeftRno2" id="chequeNeftRno2"  type="String" style="display:none"/></td>
									<td align="center"><input type="text" name="remarks2" id="remarks2"  style="display:none"/></td>
									<!-- for paymentMode  -->
									<!-- <input type="hidden" name="" id="" value=""/> -->
									<td align="center"></td>
								</tr>
							</table>
						</td>
					</tr>
				</table>
				
				<table  id="bill" width="100%">
					<thead>
						<tr>
							<td colspan="10" id=th1 align="left"><fieldset class="step"><legend>Details</legend></fieldset></td>
						</tr>
					</thead>
					<tr><td width="23%" align="right">Cash Received By</td>
						<td width="77%"><input type="text" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" name="recievedBy" id="recievedBy" value="" /> </td>
					</tr>
					<tr><td align="right">Phone No.</td>
						<td><input type="text" name="phoneNo" id="phoneNo"  class="input_field_medium validate[optional,custom[integer],minSize[10],maxSize[13]]"/> </td>
					</tr>	
				</table>	
				<table  id="bill" width="100%">
					<tr > 
						<td>&nbsp;<input type="hidden" id="episodeType" readonly="readonly" name="episodeType" size="10" value="<%if(request.getAttribute("FormBean")!=null){ %><%=form1.getEpisodeDetailsTbl().getEpisodeType()%><%} %>"/>
						</td>    
						<td align="right">
						  <%if(request.getAttribute("refundPrint")!=null&&!request.getAttribute("refundPrint").equals("") ){%>
						  		<input type="button" style="display:none" value="WithoutLogoPrint" id="print" name="print" onclick="WithoutLogoPrint();">
						    <% }else{%>
								<input type="submit" value="Save" id="save" name="save" class="addPointerEvents" onclick="return checkMandatory('save');">
						  <%}%>
						</td>
					</tr>
				</table>
				<input type="hidden" name="dispatch" id="dispatch" />
				<input type="hidden" name="refundType" id="refundType" />
				<input type="hidden" name="patId" id="patId"/>
				<input type="hidden" name="epiId" id="epiId"/>
				<input type="hidden" id="paymentTblLength" name="paymentTblLength" value="2">
				<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
			</form>
		</div>
	</div>
</body>
