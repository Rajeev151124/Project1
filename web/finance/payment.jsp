<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="com.cgsl.neura.bean.PaymentDetailsTbl" %>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="com.cgsl.neura.bean.MaterialGroupAmountVO" %>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%Utility util = Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PaymentDetailsTbl" scope="page" />
	<script type="text/javascript" src="js/usableforms.js"></script>
		<script>
			//<![CDATA[ 
			$(function(){
				$(function() {
				   $('#date').datepicker({dateFormat: 'dd/mm/yy',minDate:0});
				});
			});//]]>
			//<![CDATA[ 
			$(function(){
				$(function() {
				   $('#cdate').datepicker({dateFormat: 'dd/mm/yy',minDate:0});
				});
			});//]]>
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function validateDue(){
				var dueAmount = document.getElementById('dueAmount').value;
				if( dueAmount == 0.0){
					return false;
				}
				return true;
			} 
			function confirmService(){
				var r=confirm(msg+'\n'+ "Would You Like to Confirm The Serivce?");	
				if(r == true){
					document.getElementById('confirm').value=1;
				}else{
					document.getElementById('confirm').value=0;
				}
				alert(" CONFIRM "+ document.getElementById('confirm').value);
				return false;
			}
			function validation() {  
				var pid=document.getElementById("patientId").value; 
				var pmode=document.getElementById("paymentMode").value; 
				var ptype=document.getElementById("paymentType").value;
				var payerType	=	document.getElementById("PayerPlanId").value;
				//alert("payAmt----"+parseInt(document.getElementById("payingAmount").value));
				//alert("totBill----"+parseDouble(document.getElementById("totalBillAmount").value));
				//alert("payAmt----"+document.getElementById("payingAmount").value);
				//alert("vla--"+parseDouble(document.getElementById("payingAmount").value)!=parseDouble((document.getElementById("totalBillAmount").value)-(document.getElementById("amountPaid").value)));
				if(pid=="") { 
					alert("Please enter patientId"); 
					document.getElementById("patientId").focus(); 
					return false;
				} else if(payerType ==""){
					alert("Please Select payer type"); 
					document.getElementById("PayerPlanId").focus(); return false; 
				}
				else if(pmode=="") {
					alert("Select payment mode"); 
					document.getElementById("paymentMode").focus(); return false; 
				} else if(ptype=="") { 
					alert("Please Select payment Type"); 
					document.getElementById("paymentType").focus(); 
					return false;
				} else if(document.getElementById("payingAmount").value=="") { 
					alert("Please enter pay Amount"); 
					document.getElementById("payingAmount").focus(); 
					return false; 
				}
			/* 	} else if(parseInt(document.getElementById("payingAmount").value)!=parseInt((document.getElementById("totalBillAmount").value)-(document.getElementById("amountPaid").value))) { 
					alert("Please Collect the Total Bill Amount from the Patient"); 
					document.getElementById("payingAmount").focus(); 
					return false;  */
				 else if(document.getElementById("cardNumber").value=="") { 
					alert("Please enter card Number"); 
					document.getElementById("cardNumber").focus(); 
					return false; 
				} else if(document.getElementById("date").value=="") { 
					alert("Please enter validity date"); 
					document.getElementById("date").focus(); 
					return false; 
				} else if(document.getElementById("bankName").value=="") { 
					alert("Please Select bankname"); 
					document.getElementById("bankName").focus(); 
					return false; 
				} else if(document.getElementById("cardHolderName").value=="") { 
					alert("Please enter card holder name"); 
					document.getElementById("cardHolderName").focus(); 
					return false; 
				} else if(document.getElementById("cdate").value=="") { 
					alert("Please enter validity date"); 
					document.getElementById("cdate").focus(); 
					return false; 
				} else if(document.getElementById("approvalNo").value=="") { 
					alert("Please enter approvalNo"); 
					document.getElementById("approvalNo").focus(); 
					return false; 
				} else if(document.getElementById("cardType").value=="") { 
					alert("Please select cardtype"); 
					document.getElementById("cardType").focus(); 
					return false; 
				} else if(document.getElementById("bankName").value=="") { 
					alert("Please Select bankname"); 
					document.getElementById("bankName").focus(); 
					return false; 
				} else if(document.getElementById("cardNumber").value=="") {                                                                                 alert("Please enter card Number"); 
					document.getElementById("cardNumber").focus(); 
					return false; 
				} else if(document.getElementById("branch").value=="") {                                                                                         alert("Please enter branch name"); 
					document.getElementById("branch").focus();                                                                                          return false; 
				} 
				return true; 
			} 
			function validation2() { 
				var pid=document.getElementById("patientId").value; 
				var pmode=document.getElementById("paymentMode").value; 
				var ptype=document.getElementById("paymentType").value; 
				if(pid=="") { 
					alert("Please enter patientId"); 
					document.getElementById("patientId").focus(); 
					return false; 
				} else if(pmode=="") { 
					alert("Select payment mode"); 
					document.getElementById("paymentMode").focus(); 
					return false; 
				} else if(ptype=="") { 
					alert("Please Select payment Type"); 
					document.getElementById("paymentType").focus(); 
					return false; 
				} else if(document.getElementById("payingAmount").value=="") { 
					alert("Please enter pay Amount"); 
					document.getElementById("payingAmount").focus(); 
					return false; 
				} else if(parseInt(document.getElementById("payingAmount").value)< parseInt(document.getElementById("minAmt").value)){ 
					if(parseInt(document.getElementById("dueAmount").value)<parseInt(document.getElementById("minAmt").value)) { 
						alert("Please pay Min Amount"); 
						document.getElementById("payingAmount").focus(); 
						return false;
					} 
				} else if(document.getElementById("paymentMode").value!="cash"){
					if(document.getElementById("cardNumber").value=="") {
						alert("Please enter card Number"); 
						document.getElementById("cardNumber").focus(); 
						return false; 
					} else if(document.getElementById("date").value=="") { 
						alert("Please enter validity date"); 
						document.getElementById("date").focus(); 
						return false; 
					} else if(document.getElementById("bankName").value=="") { 
						alert("Please Select bankname"); 
						document.getElementById("bankName").focus(); 
						return false; 
					} else if(document.getElementById("cardHolderName").value=="") { 
						alert("Please enter card holder name"); 
						document.getElementById("cardHolderName").focus(); 
						return false; 
					} else if(document.getElementById("date").value=="") { 
						alert("Please enter validity date"); 
						document.getElementById("date").focus(); 
						return false; 
					} else if(document.getElementById("approvalNo").value=="") { 
						alert("Please enter approvalNo"); 
						document.getElementById("approvalNo").focus(); 
						return false; 
					} else if(document.getElementById("cardType").value=="") { 
						alert("Please select cardtype"); 
						document.getElementById("cardType").focus(); 
						return false; 
					} else if(document.getElementById("bankName").value=="") { 
						alert("Please Select bankname"); 
						document.getElementById("bankName").focus(); 
						return false; 
					} else if(document.getElementById("cardNumber").value=="") { 
						alert("Please enter card Number"); 
						document.getElementById("cardNumber").focus(); 
						return false; 
					} else if(document.getElementById("branch").value=="") { 
						alert("Please enter branch name"); 
						document.getElementById("branch").focus(); 
						return false; 
					}
				}
				 return true; 
			} 
			
			function PopupCenter(pageURL, title,w,h,criteria) {
				//var pageURL="patientSFS.jsp?criteria="+criteria;
				var left = (screen.width/2)-(w/2)+85;
				var top = (screen.height/2)-(h/2)-32;
				var targetWin = window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			function GetValueFromChild(id,firstName,alias,gender,bloodGroup,DOB,age,mobile,city,country,state,pinCode) {				
				document.getElementById('patientId').value=id; 
				document.getElementById('patientId').focus();
			}
			//function MM_openBrWindow(theURL,winName,features) { //v2.0 window.open(theURL,winName,features); }
			function set(target){ 
				document.outpatient.dispatch.value=target; 
			}
			function displayErrorMessage(val) { alert(val); }
			window.onload = function() {
		<%		String msg = "";
				if (request.getAttribute("status") != null) {
					msg = request.getAttribute("status").toString();%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'PAYMENT', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
		<%		}
				if(request.getAttribute("patientId")!=null){
					String paId=(String)request.getAttribute("patientId");%>
					document.getElementById("patientId").value='<%=paId%>';
		<%		}
				String patie = "";
				if (request.getParameter("patient") != null) {
					patie = (String) request.getAttribute("patient");%>
					document.getElementById("patientId").value='<%=patie%>';
		<%		}
				if (request.getAttribute("list") != null) {%>
					//document.getElementById("bill").style.display='block';
		<%		}%>
				<%	try {
				ArrayList bannerlist = null;
				if (request.getAttribute("Banner") != null) {
					String str = request.getAttribute("Banner").toString();
					javax.servlet.http.HttpSession sess = request.getSession(false);
					if (sess.getAttribute("BannerList") != null) {
						bannerlist = (ArrayList) sess.getAttribute("BannerList");
						if (str.equalsIgnoreCase("patientpayment")	&& bannerlist.size() > 0) {%>
							
		<%				}
					}
				}
			} catch (Exception ex) {
				ex.printStackTrace();
			}
			int j = 1;
			String patid ="";
			String s[] = new String[2];
			if(request.getParameter("patid")!=null){
				patid = request.getParameter("patid");
				s=patid.split("=");
				patid = s[1];
			}
			String fName="";
			String lName="";
			String mName="";
			String dob="";
			String gender="";
			String name="";
			String refDoc="";
			String refHos="";
			String discId="";
			String age="";
			if (request.getAttribute("FormBean") != null) {
				form = (PaymentDetailsTbl) request.getAttribute("FormBean");
				if(form.getPatientDetailsTbl()!=null){
					if(form.getPatientDetailsTbl().getFirstName()!=null){	
						fName=form.getPatientDetailsTbl().getFirstName();
					}
					if(form.getPatientDetailsTbl().getLastName()!=null){
						lName=form.getPatientDetailsTbl().getLastName();
					}
					if(form.getPatientDetailsTbl().getDob()!=null){
						dob=form.getPatientDetailsTbl().getDob().toString();
					}
					if(form.getPatientDetailsTbl().getMasterGenderTbl()!=null){
						gender=form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
					}
				}
				age=form.getAge();
				
				if(form.getEpisodeDetailsTbl()!=null){
					if(form.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null ){
						name=form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+form.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
					}
					if(form.getEpisodeDetailsTbl().getRefDoctor()!=null){
						refDoc=form.getEpisodeDetailsTbl().getRefDoctor();
					}
					if(form.getEpisodeDetailsTbl().getRefHospital()!=null){
						refHos=form.getEpisodeDetailsTbl().getRefHospital();
					}
				}
				if(form.getDiscountHeaderTbl()!=null){
					discId=form.getDiscountHeaderTbl().getDiscountId();
				}%>
				$('#patientId').attr('readonly', true);
		<%	}%>
			
			}
			function enableFields1(){ if(document.outpatient.excludeminamt.checked) { document.outpatient.authorisedBy.disabled=false; } else { document.outpatient.authorisedBy.disabled=true; } }
			function validateIntegerFields(e){ var keynum; var keychar; var numcheck; if(window.event){ keynum=e.keyCode; } else if(e.which){ keynum=e.which; } keychar=String.fromCharCode(keynum); numcheck=/\d/; return numcheck.test(keychar); }  function checkAmount() { if(parseInt(document.getElementById("payingAmount").value)!=parseInt(document.getElementById("totalBillAmount").value)) { alert("Please Collect the Total Bill Amount from the Patient"); document.getElementById("payingAmount").focus(); return false; } }			
			$(document).ready(function(){ 
				<%if(request.getAttribute("patientId")!=null && request.getAttribute("episodeId")!=null){
				%>
				<%String patId=(String)request.getAttribute("patientId");
				String epId=(String)request.getAttribute("episodeId");
				%>       
				document.getElementById("patientId").value		=	'<%=patId%>';
				document.getElementById("episodeId").value		=	'<%=epId%>';
			 	document.outpatient.dispatch.value	=	'search';
				$('#paymentMode').removeClass('validate[required]');
				$('#paymentType').removeClass('validate[required]');
				$('#payingAmount').removeClass('validate[required]');
				$('#outpatient').trigger('submit'); 
				<%}%>
		$("#outpatient").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
	});
			function mandatory(){
				$("#paymentMode").removeClass("validate[required]");
				$("#paymentType").removeClass("validate[required]");
				$("#payingAmount").removeClass("validate[required,custom[amount]]");
// 				$("#PayerPlanId").removeClass("validate[required]");
			}
			function removeValidation(){
				$("#outpatient")[0].submit();
			}
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchOpenEpisode",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						document.getElementById("patientId").readOnly=true;
						$(" #episodeId ").val( ui.item.episode );
						document.getElementById("episodeId").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("episodeId").value='';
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
			function resetServiceValue(){
				document.getElementById("patientId").value='';
				document.getElementById("patientId").readOnly=false;
				document.getElementById("episodeId").value='';
				document.getElementById("episodeId").readOnly=false;
			}
			
			function subAmount(i){
				var groupAmount		=	parseFloat(document.getElementById("totalAmount"+i).value);
				var BillAmount		=	parseFloat(document.getElementById("dueAmount").value);
				var pay				= 	parseFloat(document.getElementById("payingAmount").value);
				var discount		= 	parseFloat(document.getElementById("lessDiscount").value);
				var temp;
			if(document.getElementById("authorize"+i).checked){
				temp	=	parseFloat(pay-groupAmount);
			}else{
				temp	=	parseFloat(pay+groupAmount);
			}
			var length = document.getElementById("length").value;
			var flag= false;
			for(var j=1;j<=length;j++){
				if(document.getElementById("authorize"+j).checked){
				//alert(i)
					flag = true;
				}
			}
			if((flag ) && (BillAmount == pay)){
				document.getElementById("payingAmount").value	=	temp + discount;
			}
			if((flag ) && (BillAmount != pay)){
				document.getElementById("payingAmount").value	=	temp;
			} 
			if(!flag ){
				document.getElementById("payingAmount").value	=	temp - discount ;
			}
		}	
		/* function subAmount(i){
			var discount	=	parseFloat(document.getElementById("lessDiscount").value);
			var billAmount	=	parseFloat(document.getElementById("amount").value);
			var discountPer	=	parseFloat((discount/billAmount)*100);
			var pay	=	parseFloat(document.getElementById("payingAmount").value);
			var amount	=	parseFloat(document.getElementById("totalAmount"+i).value);
			//alert(discountPer);
			if(document.getElementById("authorize"+i).checked){
				document.getElementById("payingAmount").value	=	Math.round(parseFloat((pay-amount)+((amount*discountPer)/100)));
			}else{
				document.getElementById("payingAmount").value	=	Math.round(parseFloat((pay+amount)-((amount*discountPer)/100)));
			}
		} */
		function discountScreen(){
			//alert();
		}
		
		function selectPayer(value){
			if(value	==	"OPCR"){
				document.getElementById("groupId").style.display="none";
				document.getElementById("paymentId").style.display="none";
				//alert();
			}else{
				document.getElementById("groupId").style.display="table";
				document.getElementById("paymentId").style.display="table";
			}
		}
		
		function balance(){
			var  value	=	document.getElementById("paymentType").value;
			//alert(value);
			if(value	==	"IPRC"){
				var due		=	parseFloat(document.getElementById("dueAmount").value);
				var pay		=	parseFloat(document.getElementById("payingAmount").value);
				if(due	==	pay){
					return true;
				}else{
					alert("sds");	
					 jQuery.blockUI({ 
							theme:     true, 
							title:    'Payment', 
							message:  'Paying amount and due amount not match', 
							timeout:   2000 
						});
					return false;
				}
				//alert();
			}	
		}
		</script>
	</head>
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Payment</h3>    
				</div>
			<FORM name="outpatient" id="outpatient" action="ipdpatientpay.do" method="post">
				<table width="100%" border="0">
					<tr>
						<td colspan="2">
							<table width="100%" border="0">
								<tbody>									
									<tr >
										<td width="16%" align=right>Patient ID<span class="mandatory">*</span></td>
										<td width="30%">
			<%								String pID ="";
											if(request.getParameter("patID")!=null){
												pID = request.getParameter("patID");
											}else{
												if(form.getPatientDetailsTbl()!=null){
												pID=form.getPatientDetailsTbl().getPatientId();
											}}%>
											<input type="text" 	class="input_field_medium validate[required,custom[onlyLetterNumber]]" id="patientId" maxlength="14" size="20" name="patientId" value="<%=pID%>" />
											<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/>
											 <span class="tblFooters">
												<a href="javascript:PopupCenter('patientOpenSFS.jsp','111',835,650,'search'); ">
													<img border="0" src="images/icon_sfs.gif" class="icon">
												</a>
											</span> 
										</td>
										<td width="11%">
											<input 	name="fetch" type="submit" 	value="Search" id="fetch" onclick="set('search');mandatory();" />
										</td>
										<td>
										</td>
										<%String epdId="";
										if(form.getEpisodeDetailsTbl()!=null){
											epdId=form.getEpisodeDetailsTbl().getEpisodeId();
										}%>
										<td width="12%" align=right>	Episode ID</td>
										<td width="22%">
											<input type="text" 	class="input_field_medium" id="episodeId" readonly="readonly" size="20" 	name="episodeId" value="<%=epdId%>"/>
											<input 	type="hidden" id="receiptNo" name="receiptNo" value="<%=form.getReceiptNo()%>"/>
										</td>
									</tr>
									<tr >
										<td align=right>	Patient Name</td>
										<td >
											<input type="text" class="input_field_medium" id="patientName" readonly="readonly" size="20" name="patientName" value="<%=fName%> <%=mName%> <%=lName%>"/>
										</td>
										<td align=right>	Age</td>
										<td>
											<input 	type="text" class="input_field_medium" id="age" readonly="readonly" size="15" name="age" value="<%=age%>"/>
											<input type="hidden" id="dateofBirth" name="dateofBirth"/>
										</td>
										<td align=right>
											Gender
										</td>
										<td>
											<input type="text" class="input_field_medium" id="gender" readonly="readonly" size="20" name="gender" value="<%=gender%>"/>
										</td>
									</tr>
									<tr >
										<td align=right>Consulting Dr</td>
										<td width="18%">
											<input type="text" class="input_field_medium" id="consultingDr" readonly="readonly" size="20" name="consultingDr" value="<%=name%>"/>
										</td>
										<td align=right >Ref. Doctor	</td>
										<td >
											<input type="text" class="input_field_medium" id="refDoctor" readonly="readonly" size="15" name="refDoctor" value="<%=refDoc%>"/>
										</td>
										<td align=right 	>Ref. Hospital</td>
										<td>
											<input type="text" class="input_field_medium" id="refHospital" readonly="readonly" size="20" name="refHospital" value="<%=refHos%>"/>
										</td>
									</tr>
 									<tr >
										<td width="16%" height="27" align=right>Payer-Plan</td>
										<%	String payerId = "";
											String payerDesc = "";
											int g=0;
											if ( form.getPatientDetailsTbl() != null) {
												Hashtable ht =	util.getTPAListpayer1(form.getPatientDetailsTbl().getPatientId(),form.getEpisodeDetailsTbl().getEpisodeId());
												ArrayList listOfIds = (ArrayList) ht.get("Ids");
												
												
												if (listOfIds != null) {
												g = listOfIds.size();	%>
												<td>
											<%		for (int i = 0; i < listOfIds.size(); i++) {
														payerId = listOfIds.get(i).toString();
														payerDesc = ht.get(payerId).toString();
														if(i==0){%>
															<%=payerDesc%>	
											<%			}else{%>
															,<%=payerDesc%>
											<%			}
													}%>
													<%-- <input type="hidden"  id="payerId" name="payerId" value="<%=payerId%>"/> --%>
													</td> 
											<%	}
											}%>
									</tr> 
<%-- 									<tr>
										<td width="16%" height="27" align="right">Payer-Plan<span class="mandatory">*</span></td>
										<%	int g=0;
											if ( form.getPatientDetailsTbl() != null) {
												Hashtable ht =	util.getTPAListpayer(form.getPatientDetailsTbl().getPatientId(),form.getEpisodeDetailsTbl().getEpisodeId());
												ArrayList listOfIds = (ArrayList) ht.get("Ids");
												String id = "";
												String desc = "";
												if (listOfIds != null) {
												g = listOfIds.size();	%>
										<td>
											<select name="PayerPlanId" id="PayerPlanId" class="input_field_mdropdown validate[required]" onChange="selectPayer(this.value);">
												<option value="" rel="none">Select</option>
											<%		for (int i = 0; i < listOfIds.size(); i++) {
														id = listOfIds.get(i).toString();
														desc = ht.get(id).toString();%>
														<option value="<%=id%>" rel="none"> <%=desc%></option>
													<%}%>
											</select>
										</td>
											<% 	}
											}		
										%>									
									</tr> --%>
									<!-- sudhakar -->
									<%		String episodetype = form.getEpisodeType();
											int length	=	0;
											if (episodetype.equalsIgnoreCase("opd") || episodetype.equalsIgnoreCase("proc") || episodetype.equalsIgnoreCase("diag") || episodetype.equalsIgnoreCase("hlck") || episodetype.equalsIgnoreCase("emg")) {
												if(request.getAttribute("totalAmount")!=null){
													MaterialGroupAmountVO vo	=	new MaterialGroupAmountVO();
													ArrayList al 				=	(ArrayList)request.getAttribute("totalAmount");%>
									<tr >
										<td colspan="6">
											<table width="100%" style="display:table;" id="groupId">
												<tr><td colspan="4"><fieldset class="step"><legend>Service Details</legend></fieldset></tr>
													<tr  class="hder" width="100%">
														<th width="200" align="center">S.No</th>
														<th width="300" align="center">Service Group Name</th>
														<th width="200" align="center">Amount</th>
														<th width="200" align="center">Authorize</th>
													</tr>
											<input type="hidden" id="length" name="length" value="<%=al.size()%>"/>
											<% length=al.size();
												for(int i=1; i<=al.size();i++){
												vo	=	(MaterialGroupAmountVO)al.get(i-1);
												%>
													<tr  width="100%">
														<input type="hidden" id="materialGroupId<%=i%>" name="materialGroupId<%=i%>" value="<%=vo.getMaterialGroupSpId()%>"/>
														<td width="200" align="center"><%=i%></td>
													<%-- 	<td width="300" align="center"><%=vo.getMaterialGroupSpDesc()%></td> --%>
														<td width="200" align="center"><input type="text" id="materialGroupDesc<%=i%>" readonly="readonly" size="30" name="materialGroupDesc<%=i%>" value="<%=vo.getMaterialGroupSpDesc()%>"/></td>
														<td width="200" align="center"><input type="text" id="totalAmount<%=i%>" readonly="readonly" size="30" name="totalAmount<%=i%>" value="<%=vo.getTotalAmount()%>"/></td>
														<td width="200" align="center"><input type="checkbox" id="authorize<%=i%>" name="authorize<%=i%>" onclick="subAmount(<%=i%>)"/></td>
													</tr>
											<% }%>
											</table>
										</td>	
									</tr>
										<%}	
										}		
									%>
									<!-- end sudhakar -->
									<!-- <tr>
									<td align=right colspan="3">Payment Mode<span class="mandatory">*</span></td>
										<td align=left colspan="4">
											<select name="paymentMode" id="paymentMode" class="input_field_mdropdown validate[required]">
												<option rel="none" value="">select</option>
												<option rel="none" 	value="cash">Cash</option>
												<option rel="credit" value="CreditCard">CreditCard</option>
												<option rel="credit" value="DebitCard">DebitCard</option>
												<option rel="cheque1" value="Cheque">Cheque</option>
											</select>
										</td>									
									</tr> -->
									<tr>
									<%						
										if (episodetype.equalsIgnoreCase("")) {%>
										<td colspan="3" align=right>Transaction Type<span class="mandatory">*</span></td>
											<td align=left colspan="4">
											<select name="paymentType" id="paymentType" class="input_field_mdropdown validate[required]">
												<option value="" rel="none">select</option>
												<option value="OPCS" rel="none">OP Bill No. for Cash Patients</option>
												<option value="OPCR" rel="none">OP Bill No. for Credit Patients</option>
												<option value="IPRC" rel="none">IP Incoming Payment</option>
												<option value="IPAR" rel="none">IP Advance Payment</option>
											</select>
										</td>
				<%						}
										if (episodetype.equalsIgnoreCase("opd") || episodetype.equalsIgnoreCase("proc") || episodetype.equalsIgnoreCase("diag") || episodetype.equalsIgnoreCase("hlck") || episodetype.equalsIgnoreCase("emg")) {%>
										<td colspan="3" align=right>Transaction Type<span class="mandatory">*</span></td>
				<%							if(payerId.equals("0110000006")){//self %>
												<!-- <td align=left colspan="4">	<select	name="paymentType" id="paymentType" class="input_field_mdropdown validate[required]" onChange="selectPayer(this.value)";> -->
												<td align=left colspan="4">	<select	name="paymentType" id="paymentType" class="input_field_mdropdown validate[required]">	
													<option value="" rel="none">select</option>
													<option value="OPCS" rel="none">OP Bill No. for Cash Patients</option>
												</select>
												</td>	
				<%							}else{%>
												<!-- <td align=left colspan="4">	<select	name="paymentType" id="paymentType" class="input_field_mdropdown validate[required]" onChange="selectPayer(this.value)";> -->
												<td align=left colspan="4">	<select	name="paymentType" id="paymentType" class="input_field_mdropdown validate[required]" >
														<option value="" rel="none">select</option>
														<option value="OPCS" rel="none">OP Bill No. for Cash Patients</option>
														<option value="OPCR" rel="none">OP Bill No. for Credit Patients</option>
													</select>
												</td>
				<%								}
											}
										if (episodetype.equalsIgnoreCase("ipd")|| episodetype.equalsIgnoreCase("dac")) {%>
										<td colspan="3" align=right>Transaction Type<span class="mandatory">*</span></td>
										<td align=left colspan="4">
											<select name="paymentType" id="paymentType" class="input_field_mdropdown validate[required]">
												<option value="" rel="none">select</option>
												<option value="IPRC" rel="none">IP Incoming Payment</option>
												<option value="IPAR" rel="none">IP Advance Payment</option>
											</select>
										</td>
				<%						}%>									
									</tr>
									<tr>
										<!-- <td colspan="7">
											 <table width="100%" style="display:table;" id="paymentId"> 
											<table width="100%"  id="paymentId">-->
												<td align=right colspan="3">Payment Mode<span class="mandatory">*</span></td>
												<td align=left colspan="4"> 
													<select name="paymentMode" id="paymentMode" class="validate[required]">
														<option  value="" rel="none">Select</option>
															<% try{
																 Hashtable ht			=	util.getPaymentModeList() ;
																 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
																 Integer id				=	0;
																 String desc			=	"";
																 for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();
																	if(desc.equalsIgnoreCase("cash") || desc.equalsIgnoreCase("Net Banking")){%>
																		<option value="<%=id%>" rel="none"> <%=desc%></option>
																	<%}if(desc.equalsIgnoreCase("credit card") || desc.equalsIgnoreCase("debit card")){%>
																		<option value="<%=id%>" rel="credit"> <%=desc%></option>
																	<%}
																	%>
																		
															  <% }	
															}catch(Exception ex){
																ex.printStackTrace();
															} %>	
													</select>
												 </td>
											<!--</table> 
										</td>	-->
									</tr>
									<tr >
				<%						double dietamount = form.getDietbillAmount();
										double dietminamount = form.getDietminAmt();
										double billamount = form.getAmount();
										
										double totalbill1 = (dietamount * 1) + (billamount * 1);
										double minamt = 0.00;
										if(form.getTotalMinAmount()!=null){
											minamt = form.getTotalMinAmount();
										}
										double totalminamt = (dietminamount * 1) + (minamt * 1);
										double discount = form.getTotalDiscount();
										double totalbill = totalbill1 - discount;
										double amountpaid = form.getAmtPaid();
										double utilised = form.getUtilisedAmount();
										double totalpaid = (amountpaid * 1) + (utilised * 1);
										double due = totalbill - totalpaid;
										double authAmt	=0;
										if(form!=null && form.getAuthorizedAmt()!=null){
											
											authAmt	=	form.getAuthorizedAmt();
										}
										due = due - authAmt;
										%>
										<td align=right colspan="3">Bill Amount</td>
										<td align=left colspan="4">
											<input type="text" class="input_field_medium" id="amount" readonly="readonly" size="11" name="amount" value="<%=df.format(totalbill1)%>"/>
										</td>
									</tr>
									<tr >
										<td align=right colspan="3">Less Discount</td>
										<td colspan="4" align=left>
											<input type="text" class="input_field_medium" id="lessDiscount" readonly="readonly" size=11 name="lessDiscount" onblur="getTotal()" value="<%=df.format(form.getTotalDiscount())%>"/>
											<input	type="hidden" id="discountID" name="discountID" value="<%=discId%>"/>
										</td>
									</tr>
									<tr >
										<td align=right colspan="3">Total Bill Amount</td>
										<td colspan="4" align=left>
											<input type="text" 	class="input_field_medium" id="totalBillAmount" 	readonly="readonly" size=11 name="totalBillAmount" 	value="<%=df.format(totalbill)%>"/>
										</td>
									</tr>
			<%						if (episodetype.equalsIgnoreCase("opd") || episodetype.equalsIgnoreCase("proc") || episodetype.equalsIgnoreCase("diag") || episodetype.equalsIgnoreCase("hlck") || episodetype.equalsIgnoreCase("emg")) {%>
									<tr >
										<td align=right colspan="3">Amt-Paid</td>
										<td colspan="4" align=left>
											<input type="text" class="input_field_medium" id="amountPaid" readonly="readonly" size=11 name="amountPaid" 	value="<%=df.format(form.getAmtPaid())%>"/>
										</td>
									</tr>
			<%						}
									if (episodetype.equalsIgnoreCase("ipd")|| episodetype.equalsIgnoreCase("dac")) {%>
									<tr >
										<td align=right colspan="3">Minimum Amount</td>
										<td colspan="4" align=left>
											<input type="text"	class="input_field_medium" 	id="minAmt" readonly="readonly" size=11 name="minAmt" value="<%=df.format(totalminamt)%>"/>
										</td>
									</tr>
									<%if(g>1){%>
									<tr >
										<td align=right colspan="3">Payer Utilized Amt</td>
										<td colspan="4" align="left">
											<input type="text" 	class="input_field_medium" 	id="utilisedAmount" readonly="readonly" size=11 name="utilisedAmount" value="<%=df.format(form.getUtilisedAmount())%>"/>
										</td>
									</tr>
									<%}%>
									<tr	>
										<td align=right colspan="3">Amt-Paid</td>
										<td align=left colspan="2">
											<input  type="text"	class="input_field_medium" id="amountPaid" readonly="readonly" size=11 name="amountPaid" value="<%=df.format(form.getAmtPaid())%>"/>
										</td>
										<td align=right >Total Amt-Paid</td>
										<td  align=left colspan="1">
											<input  type="text"	class="input_field_medium" id="totalAmount" 	readonly="readonly" size=11 name="totalAmount" value="<%=df.format(totalpaid)%>"/>
										</td>
									</tr>
				<%					}	%>
									<tr >
										<td align=right colspan="3">Amount Due</td>
										<td colspan="4" align=left>
											<input type="text" 	class="input_field_medium" id="dueAmount" readonly="readonly" size=11 name="dueAmount" value="<%=df.format(due)%>"/>
											<input 	type="hidden" id="fullPayment" 	size=11 name="fullPayment" value=""/>
											<input 	type="hidden" id="payerplanId" size=11 	name="payerplanId" 	value="<%=form.getPayerplanId()%>"/>
											<input 	type="hidden" id="episodeType" 	size=11 name="episodeType" 	value="<%=form.getEpisodeType()%>"/>
										</td>
									</tr>
									<tr >
										
										<td align=right colspan="3">Paying Amount<span class="mandatory">*</span></td>
										<td colspan="4" align=left>
										<%if (episodetype.equalsIgnoreCase("opd") || episodetype.equalsIgnoreCase("proc") || episodetype.equalsIgnoreCase("diag") || episodetype.equalsIgnoreCase("hlck") || episodetype.equalsIgnoreCase("emg")) {%>
											<input type="text" class="input_field_medium validate[required,custom[amount]]" id="payingAmount"  readonly="readonly" maxlength="12" size=20 name="payingAmount"  value="<%=df.format(due)%>"/>
										<%}else if(episodetype.equalsIgnoreCase("ipd")|| episodetype.equalsIgnoreCase("dac")) {%>
											<input type="text" class="input_field_medium validate[required,custom[amount]]" id="payingAmount" maxlength="12" size=20 name="payingAmount"  value="<%=df.format(due)%>"/>
										<%}else{%>
											<input type="text" class="input_field_medium validate[required,custom[amount]]" id="payingAmount"  readonly="readonly" maxlength="12" size=20 name="payingAmount"  value="<%=df.format(due)%>"/>
										<%}%>	
										</td>
									</tr>
 									<%if (episodetype.equalsIgnoreCase("opd") || episodetype.equalsIgnoreCase("proc") || episodetype.equalsIgnoreCase("diag") || episodetype.equalsIgnoreCase("hlck") || episodetype.equalsIgnoreCase("emg")) {%>
 									<tr >
										<td align=right colspan="3">Authorized Amount</td>
										<td colspan="4" align=left>
											<input type="text" class="input_field_medium" id="authAmt" readonly="readonly" size=11 name="authAmt" 	value="<%=df.format(authAmt)%>"/>
										</td>
									</tr>
									<%} %> 
									<TR>
										<input type="hidden" name="confirm" id="confirm" >
										<TH class=tblFooters align=right colSpan=7>
											
					<%			if ((episodetype.equalsIgnoreCase("opd") || episodetype.equalsIgnoreCase("proc") || episodetype.equalsIgnoreCase("diag") || episodetype.equalsIgnoreCase("hlck") || episodetype.equalsIgnoreCase("emg")) && length>0) {%>
											<input type="submit" id="save" name="save" value="Save" onclick="set('saveoutpatient');return validation();">
											<input type="button" id="discount1" name="discount1" value="Discount" onclick="document.location.href='pdiscount.do?patiId=<%=pID%>&episId=<%=epdId%>'">
					<%			}
								if (episodetype.equalsIgnoreCase("ipd")|| episodetype.equalsIgnoreCase("dac")) {%>
											<input type="submit" id="save" name="save" value="Save" onclick="set('saveinpatient'); return balance();">
											<input type="button" id="discount1" name="discount1" value="Discount" onclick="document.location.href='pdiscount.do?patiId=<%=pID%>&episId=<%=epdId%>'">
					<%			}%>
											<input 	type="submit" id="reset" name="reset" onclick="set('resetbill');return removeValidation();" value="Reset"/>
											<input type="hidden" id="dispatch" name="dispatch">
											<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
										</TH>
									</TR>
								</tbody>
							</table>
							<TABLE class=data id="bill" width="88%" style="display:none;">
								<THEAD>
									<TR>
										<TD colspan="10" id=th1 align="left"><fieldset class="step">
									<legend>BillDetails</legend>
								</fieldset></TD>
									</TR>
								</THEAD>
								<THEAD>
									<TR class="hder">
										<TH width="14%" id=th5 >Service Name</TH>
										<TH width="14%" id=th6 >Service Price</TH>
										<TH width="14%" id=th6>discount</TH>
										<TH width="14%" id=th6>Final price</TH>
									</TR>
								</THEAD>
								<%	ArrayList al = null;
									try {
										al = (ArrayList) request.getAttribute("list");
										if (al != null) {
											
											Iterator it = al.iterator();
											while (it.hasNext()) {
												PaymentDetailsTbl pBean = (PaymentDetailsTbl) it.next();
												double sprice = pBean.getSerprice();
												double amt = pBean.getDiscAmount();
												double tprice = sprice - amt;
												String quan = "servicePrice" + j;
												String pr = "serviceRender" + j;
												String da = "discAmount" + j;
												String price = "price" + j;
												String minAmt = "minAmt" + j;%>
												<TR >
													<td width="14%">
														<input type="text" id="<%=pr%>" name="<%=pr%>" readonly value="<%=pBean.getSerName()%>"/>
													</td>
													<td width="14%">
														<input type="text" id="<%=quan%>" name="<%=quan%>" readonly value="<%=df.format(pBean.getSerprice())%>"/>
													</td>
													<td width="14%">
														<input type="text" id="<%=da%>" name="<%=da%>" readonly value="<%=df.format(pBean.getDiscAmount())%>"/>
													</td>
													<td width="14%">
														<input type="text" id="<%=price%>" name="<%=price%>" readonly value="<%=df.format(tprice)%>"/>
														<input type="hidden" id="<%=minAmt%>" name="<%=minAmt%>" readonly value="<%=pBean.getTotalMinAmount()%>"/>
													</td>
												</TR>
								<%				j++;
											}
										}
									} catch (Exception e1) {
										e1.printStackTrace();
									}%>
							</TABLE>
							<input type="hidden" name="tablelength" value="<%=j%>"/>
							<TABLE class=data rel="credit" id="credit" width="100%" align=center>
								<THEAD>
									<TR>
										<TD colspan="7" id=th1 align="left"><fieldset class="step">
									<legend>Credit/Debit card Details</legend>
								</fieldset></TD>
									</TR>
								</THEAD>
								<TBODY>
									<TR>
										<TD id=th2>Card No<span class="mandatory">*</span></TD>
										<TD id=th3>Card Holder name<span class="mandatory">*</span></TD>
										<TD id=th3>Validity Date<span class="mandatory">*</span></TD>
									</TR>
								</TBODY>
								<TBODY>
									<TR >
										<TD>
											<input class="input_field_medium validate[required, custom[onlyNumbers,maxSize[16]]]" id="cardNumber" size="20" name="cardNumber" maxlength="16" value=""/>
										</TD>
										<TD>
											<input class="input_field_medium validate[required,custom[onlyLetterSp]]" id="cardHolderName" value="" size="25" name="cardHolderName" />
										</TD>
										<td>
											<input class="input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker" id="date" size="10" name="date"  />
										</td>
									</TR>
									<TR class=even>
										<TD>Bank<span class="mandatory">*</span></TD>
										<TD>Card Type<span class="mandatory">*</span></TD>
										<TD>Approval No<span class="mandatory">*</span></TD>
									</TR>
									<TR >
										<TD>
											<select id="bankName" name="bankName"class="input_field_mdropdown validate[required]">
												<option value="" rel="none">Select</option>
												<%
												try {
													Hashtable ht = util.getBankList();
													ArrayList listOfIds = (ArrayList) ht.get("Ids");
													int id = 0;
													String desc = "";
													for (int i = 0; i < listOfIds.size(); i++) {
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();%>
													<option rel="none" value="<%=id%>"><%=desc%></option>
								<%					}
												} catch (Exception ex) {
													ex.printStackTrace();
												}%>
											</select>
										</TD>
										<TD>
											<select id="cardType" name="cardType" class="input_field_mdropdown validate[required]">
												<option value="" rel="none">Select</option>
												<option value="VISA" rel="none">VISA</option>
												<option value="GoldCard" rel="none">Gold Card</option>
												<option value="Mastercard" rel="none">Master card</option>
											</select>
										</TD>
										<TD>
											<input class="input_field_medium validate[required]" id="approvalNo" value="" size="10" name="approvalNo" />
										</TD>
									</TR>
								</TBODY>
							</TABLE>
							<TABLE class=data rel="cheque1" id="cheque1" width="31%" align=center>
								<THEAD>
									<TR>
										<TD colspan="7" id=th1 align="left"><fieldset class="step">
									<legend>Cheque Details</legend>
								</fieldset></TD>
									</TR>
								</THEAD>
								<TBODY>
									<TR class=even>
										<TD id=th2 align="left">ChNO<span class="mandatory">*</span></TD>
										<TD id=th2 align="left">Validity Date<span class="mandatory">*</span></TD>
									</TR>
									<TR >
										<TD align="left">
											<input class="input_field_medium validate[required,custom[onlyNumbers]]" id="cardNumber" value="" size="20" name="cardNumber" maxlength="10"/>
										</TD>
										<td>
											<input class="input_field_medium validate[required] text-input datepicker" id="cdate" size="10" name="cdate" />
										</td>
									</TR>
									<TR class=even>
										<TD>Bank<span class="mandatory">*</span></TD>
										<TD>branch<span class="mandatory">*</span></TD>
									</TR>
									<TR >
										<TD>
											<select id="bankName" name="bankName" class="input_field_mdropdown validate[required]">
												<option value="" rel="none">Select</option>
											<%	try {
													Hashtable ht = util.getBankList();
													ArrayList listOfIds = (ArrayList) ht.get("Ids");
													int id = 0;
													String desc = "";
													for (int i = 0; i < listOfIds.size(); i++) {
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();%>
													<option  rel="none" value="<%=id%>"><%=desc%></option>
											<%		}
												} catch (Exception ex) {
													ex.printStackTrace();
												}%>
											</select>
										</TD>
										<TD>
											<input class="input_field_medium validate[required,custom[onlyLetterSp]]" id="branch" value="" size="10" name="branch" />
										</TD>
									</TR>
								</TBODY>
							</TABLE>
						</td>
					</tr>		
				</table>			
			</form>
		</div>
		</div>
	</body>