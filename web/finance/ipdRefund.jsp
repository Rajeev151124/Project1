<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.text.NumberFormat"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<% Utility util = Utility.getInstance(); %>
 <jsp:useBean id="form" class="com.cgsl.neura.bean.CreditNoteTbl" scope="page" />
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
	<%
		TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);	
	%>
	
	<%-- added code for refundType--%>
	
 <%-- commented by uday. need to chech	
 
 $(document).ready(function (){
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
			if(list!=null && list.size()>0){
				Iterator it = list.iterator();
				while(it.hasNext()){
					Object[] obj  = (Object[])it.next();
						cancldServPrice = cancldServPrice+Double.parseDouble(obj[0].toString());
						if(obj.length>6 && obj[2]!=null){
							discAmt = discAmt+Double.parseDouble(obj[2].toString());
						}
						refundAmt = cancldServPrice-discAmt;
				}
			}
		}%>
	   document.getElementById('refund').value='<%=df.format(refundAmt)%>';
	   document.getElementById('amt2').value='<%=df.format(refundAmt)%>';
	<%  if(request.getAttribute("FormBean") != null) {
			form1	=	(PaymentDetailsTbl)request.getAttribute("FormBean");
			discAmt = form1.getTotalDiscount();%>
			document.getElementById('discount').value='<%=df.format(discAmt)%>';
			<%if(form1.getPatientPaymentHeaderTbl() != null){%>  
				document.getElementById('receiptNo').value='<%=form1.getReceiptId()%>';
				document.getElementById('patientId').value='<%=form1.getPatientDetailsTbl().getPatientId()%>';
				document.getElementById('episodeId').value='<%=form1.getEpisodeDetailsTbl().getEpisodeId()%>';
				document.getElementById('billNo').value='<%=form1.getReceiptId()%>';
				document.getElementById('patientName').value='<%=form1.getPatientDetailsTbl().getFirstName()%>';
				document.getElementById('totAmount').value='<%=df.format(form1.getAmount())%>';
	<%			amt_paid = form1.getPatientPaymentHeaderTbl().getAmountReceived();%>	  
				document.getElementById('amtPaid').value='<%=df.format(form1.getPatientPaymentHeaderTbl().getAmountReceived())%>';
				//amt_paid = amt_paid+discAmt;
				//refundAmt=amt_paid-(form1.getAmount()+form1.getCanceldiscAmount());
				//refundAmt=amt_paid-form1.getAmount();
				//document.getElementById('refund').value='<%=df.format(refundAmt)%>';
	<%	   		double netAmt=0.00;
				netAmt=form1.getPatientPaymentHeaderTbl().getAmountReceived()-refundAmt;%>
				document.getElementById('netAmt').value='<%=df.format(netAmt)%>';
	<%		}
		}
		//int specialRole=0;	
		//if(request.getAttribute("specialConstraint")!=null){
			//specialRole=(Integer)request.getAttribute("specialConstraint");
			//System.out.println("specialRole----"+specialRole);
			//if(specialRole!=1009){%>
				//$("select[name='paymentMode2'] option[value!='1001']").attr("disabled", true);
		<%	//}else{%>
				//$("select[name='paymentMode2'] option[value!='1001']").attr("disabled", false);
		<%//}
		//}	
		
		if(request.getAttribute("displayStatus")!=null && !request.getAttribute("displayStatus").equals("")){%>
			document.getElementById('refundType').value='<%=request.getAttribute("displayStatus")%>';
			<%if(request.getAttribute("displayStatus").equals("CurrentDate")){%>
				document.getElementById('paymentDetailsCurrentDate').style.display="table";
			<%}else if(request.getAttribute("displayStatus").equals("CurrentDateMultiMode")){%>
				document.getElementById('paymentDetailsCurrentDateMultiMode').style.display="table";
			<%}else if(request.getAttribute("displayStatus").equals("OtherDate")){%>
					document.getElementById('paymentDetailsOtherDate').style.display="table";
					document.getElementById('amt2').value=document.getElementById('refund').value;
			<%}	
		}%>
	}); --%>
	
	
	
	<%-- end of the code for refundType--%>
	
	function saveValidations(target){
		$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
		//alert("111  "+target);
		var paymodeamt = document.getElementById('amt2').value;
		var amt = document.getElementById('creditNoteAmount').value;
		if(parseFloat(amt) != parseFloat(paymodeamt)){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'REFUND', 
					message:  'Amount not match in Refund mode', 
					timeout:   2000 
				});
				return false;
			}
			var pid = document.getElementById('patientId').value;
			if(pid==""){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Credit Note', 
					message:  'Enter Patient Id', 
					timeout:   2000 
				});
				return false;
			}
			//alert("2222  "+target);
			var due = document.getElementById('totalDueAmt').value;
			var amt = document.getElementById('creditNoteAmount').value;
			if(due<0){
				if(amt>0){
					var dueAmt = due.split("-");
					if(parseFloat(amt)!=parseFloat(dueAmt[1])){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Credit Note', 
							message:  'Credit amount should be equal to Total Due Amount', 
							timeout:   2000 
						});
						document.getElementById('creditNoteAmount').value = "";
						document.getElementById('creditNoteAmount').focus();
						return false;
					}
				}else{
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Credit Note', 
						message:  'Enter Credit Amount', 
						timeout:   2000 
					});
					document.getElementById('creditNoteAmount').focus();
					return false;
				}
			}else{
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Credit Note', 
					message:  'No Credit Amount for this patient', 
					timeout:   2000 
				});
				return false;
			}
		//alert("3333  "+target);		
			var refundType	=	document.getElementById("refundType").value;
			var refund		=	document.getElementById("totalDueAmt").value;
			var creditAmt   = document.getElementById('creditNoteAmount').value;
			//alert("refund   "+refund);	
			if(refundType == 'CurrentDate'){
			//alert("CurrentDate   "+refund);	
				var modeId	=	document.getElementById("paymentMode2").value;
				if(modeId == 1001) {					
					var tbl = document.getElementById('paymentTbl');
					var lastRow = tbl.rows.length;
					var amt=0.00;
					for(var i=2;i<lastRow;i++){
						if(document.getElementById("amt"+i).value !=''){
							amt	=	amt	+	parseFloat(document.getElementById("amt"+i).value);
						}	
					}
					//alert("amt  "+amt);	
					//alert("refund  "+refund);	
					if(amt > creditAmt){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Refund', 
							message:  'Can not give more than Refund Amount', 
							timeout:   2000 
						});
						return false;
					}					
					/* var amt	=	parseFloat(document.getElementById("amt2").value);
					if(refund != amt){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'PAYMENT', 
							message:  'Amount not match in Refund mode', 
							timeout:   2000 
						});
						return false;
					} */
				}else{
					var paidAmt	=	document.getElementById("creditNoteAmount").value;
					if(refund != paidAmt){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'PAYMENT', 
						//message:  'Unable To Give Partial Refund Amount On The Bill',
						message:  'Partial Amount Can be refunded Next Day',
						timeout:   2000 
					});
					return false;
				}
				}
			}else if(refundType == 'CurrentDateMultiMode'){
			//alert("CurrentDateMultiMode   "+refund);	
				var noModes	=	document.getElementById("modeLength").value;
				//alert("CurrentDateMultiMode 111  "+refund);
				document.getElementById("paymentTblLength").value=noModes;
				//alert("CurrentDateMultiMode  2222 "+refund);
				var paidAmt	=	document.getElementById("creditNoteAmount").value;
				//alert("CurrentDateMultiMode 3333 paidAmt "+paidAmt);	
				if(creditAmt != paidAmt){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'PAYMENT', 
						message:  'Partial Amount Can be refunded Next Day',
						timeout:   2000 
					});
					return false;
				}
			}else if(refundType == 'OtherDate'){
			//alert("OtherDate   "+refund);
				var tbl = document.getElementById('paymentTbl');
				var lastRow = tbl.rows.length;
				var amt=0.00;
				for(var i=2;i<lastRow;i++){
					if(document.getElementById("amt"+i).value !=''){
						amt	=	amt	+	parseFloat(document.getElementById("amt"+i).value);
					}	
				}
				if(amt > creditAmt){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'PAYMENT', 
						message:  'Can not give more than Refund Amount', 
						timeout:   2000 
					});
					return false;
				}
			}			
			document.insertForm.dispatch.value=target;
			return true;
		}
		function validatePatID(target){
			var pid=document.getElementById("patientId").value;
			if(pid==""){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'IPD Refund', 
					message:  'Please Enter Patient Id', 
					timeout:   2000 
				});
				document.getElementById("patientId").focus();
				return false;
			}
			document.insertForm.dispatch.value=target;
			return true;
		}
		
		function validateCreditNo(target){
			var no=document.getElementById("creditNoteId").value;
			if(no==""){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'IPD Refund', 
					message:  'Please Enter Ipd Refund No', 
					timeout:   2000 
				});
				document.getElementById("creditNoteId").focus();
				return false;
			}
			document.insertForm.dispatch.value=target;
			return true;
		}
		function validateCreditAmt(amt){
			var due = document.getElementById('totalDueAmt').value;
			if(due<0){
				if(amt>0){
					var dueAmt = due.split("-");
					if(parseFloat(amt)!=parseFloat(dueAmt[1])){
						alert("Credit amount should be equal to Total Due Amount");
						document.getElementById('creditNoteAmount').value = "";
						document.getElementById('creditNoteAmount').focus();
					}
				}else{
					alert("Enter Credit Amount");
					document.getElementById('creditNoteAmount').focus();
				}
			}
		}
		function set(target){
			$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
			document.insertForm.dispatch.value=target;
		}
		function MM_openBrWindow(theURL,winName,features){ 
			window.open(theURL,winName,features);
		}
		var wind=""; 
		function printFile(crId){
			wind = window.open("Prints/CRNT"+crId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind.window.focus();
		}
		function closeWin(){
			if(wind && wind.open() && !wind.closed)wind.close();
		}
		function ismaxlength(obj){
			var mlength=obj.getAttribute? parseInt(obj.getAttribute("maxlength")) : ""
			if (obj.getAttribute && obj.value.length>mlength)
				obj.value=obj.value.substring(0,mlength)
		}
		$(document).ready(function (){
			$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			//document.getElementById('hiddentable').style.display = "none";
		<%	if(request.getAttribute("status")!=null){
				String status =(String)request.getAttribute("status"); 
					if(request.getAttribute("creditId")!=null){
					String creditNo=(String)request.getAttribute("creditId");%>
					document.getElementById("tempId").value='<%=creditNo%>';
					$('<div></div>').appendTo('body')
						.html('<div><h6><%=status%> <br> Do you want to print details?</h6></div>')
						.dialog({
							modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
							width: 'auto', resizable: false,
							buttons: {
								No: function () {
									$(this).dialog("close");
								},
								Yes: function () {
									document.insertForm.dispatch.value	=	'print';
									$("#insertForm")[0].submit();
									$(this).dialog("close");
								}
							},
							close: function (event, ui) {
								$(this).remove();
							}
						});
				<%}else{%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Credit Note', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		 <% 	}
			}  	%>
	<%		if(request.getAttribute("printCrId")!=null){
				String id = request.getAttribute("printCrId").toString(); %>
				printFile('<%=id%>');
		<% 	}
			double dis=0,rAmt=0,vAmt=0,tAmt=0,selfShare=0,payerShare=0;
			double totDue = 0;
			
			//double due		=0.0; //added variable for due amount : author: uday
			String name="";
			String age="";
			String gender="";
			String address="";
			String refDoc="";
			String refHos="";
			String docName="";
			String creditNoteNo = "";
			SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
			if(request.getAttribute("CreditNoteBean")!=null){
				form=(CreditNoteTbl)request.getAttribute("CreditNoteBean");
				if(form!=null){
					if(form.getCreditNoteId()!=null){%>
						document.getElementById("creditNoteId").value='<%=form.getCreditNoteId()%>';
						document.getElementById("tempId").value='<%=form.getCreditNoteId()%>';
						document.getElementById("print").disabled=false;
			<%		} 	
					if(form.getPatientDetailsTbl()!=null){
						if(form.getPatientDetailsTbl().getFirstName()!=null){
							name=form.getPatientDetailsTbl().getFirstName();
						}if(form.getPatientDetailsTbl().getLastName()!=null){
							name=name+" "+form.getPatientDetailsTbl().getLastName();
						}if(form.getPatientDetailsTbl().getDob()!=null){
							age=util.convertDatetoAge(sdf.format(form.getPatientDetailsTbl().getDob()));
						}if(form.getPatientDetailsTbl().getMasterGenderTbl()!=null){
							gender=form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
						}if(form.getPatientDetailsTbl().getCorrHsno()!=null && !form.getPatientDetailsTbl().getCorrHsno().equals("")){
							address			=	form.getPatientDetailsTbl().getCorrHsno();
						}if(form.getPatientDetailsTbl().getCorrStreet()!=null && !form.getPatientDetailsTbl().getCorrStreet().equals("")){
							address			=	"\n"+address	+	form.getPatientDetailsTbl().getCorrStreet();
						}if(form.getPatientDetailsTbl().getCorrCity()!=null && !form.getPatientDetailsTbl().getCorrCity().equals("")){
							address			=	"\n"+address	+	form.getPatientDetailsTbl().getCorrCity();
						}%>
						document.getElementById("patientId").value='<%=form.getPatientDetailsTbl().getPatientId()%>';
						document.getElementById("patientName").value='<%=name%>';
						document.getElementById("age").value='<%=age%>';
						document.getElementById("gender").value='<%=gender%>';
		<%			}if(form.getEpisodeDetailsTbl()!=null){
						if(form.getEpisodeDetailsTbl().getRefHospital()!=null){
							refHos=form.getEpisodeDetailsTbl().getRefHospital();
						}if(form.getEpisodeDetailsTbl().getRefDoctor()!=null){
						if(form.getEpisodeDetailsTbl().getMasterReferralSourceTbl()!=null && form.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceId()==1004){
						refDoc=form.getEpisodeDetailsTbl().getRefDoctor();
					}else{
					}
					}if(form.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
							if(form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null && form.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null){
								docName=form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+form.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
							}
						}%>
						document.getElementById("episodeId").value='<%=form.getEpisodeDetailsTbl().getEpisodeId()%>';
						document.getElementById("refDoctor").value='<%=refDoc%>';
						document.getElementById("refHospital").value='<%=refHos%>';
						document.getElementById("consultingDr").value='<%=docName%>';
		<%			}if(form.getTotalBillAmount()!=null){%>
						document.getElementById("totalBillAmount").value='<%=df.format(form.getTotalBillAmount())%>';
		<%			}if(form.getTotalDiscountAmount()!=null){
						dis=form.getTotalDiscountAmount();%>
						document.getElementById("totalDiscountAmount").value='<%=df.format(form.getTotalDiscountAmount())%>';
		<%			}/* if(form.getTotalRefundAmount()!=null){
						rAmt=form.getTotalRefundAmount(); */%>
	 					
		<%			
					double sum = dis + rAmt;
					double netAmt=0.00;
					if(form.getTotalBillAmount()!=null){
						netAmt=form.getTotalBillAmount();
					}
					netAmt=netAmt-sum;
					form.setNetAmount(netAmt);
					if(form.getSelfUtilizedAmount()!=null){%>
						document.getElementById("selfUtilizedAmount").value='<%=df.format(form.getSelfUtilizedAmount())%>';
		<%			}if(form.getPayerUtilizedAmount()!=null){
						payerShare=form.getPayerUtilizedAmount();%>
						document.getElementById("payerUtilizedAmount").value='<%=df.format(form.getPayerUtilizedAmount())%>';
		<%			}
					if(form.getNetAmount()!=null){%>
						document.getElementById("netAmount").value='<%=df.format(form.getNetAmount())%>';
		<%			}if(form.getPatientPaidAmount()!=null){
						selfShare=form.getPatientPaidAmount();%>
						document.getElementById("patientPaidAmount").value='<%=form.getPatientPaidAmount()%>';
		<%			}
					totDue = netAmt - payerShare;
					totDue = totDue - selfShare;
					form.setTotalDueAmount(totDue);
					if(form.getTotalDueAmount()!=null){%>
						document.getElementById("totalDueAmount").value='<%=df.format(form.getTotalDueAmount())%>';
		<%				if(form.getTotalDueAmount()!=0){%>
							document.getElementById("patientId").readOnly=true;
							/* document.getElementById("afocus").style.display='none'; */
		<%				}
					}
					if(form.getCreditNoteAmount()!=null){%>
						//document.getElementById("creditNoteAmount").value='<%=form.getCreditNoteAmount()%>';
						document.getElementById("creditAmt2").value='<%=df.format(form.getCreditNoteAmount())%>';
						/* document.getElementById('paymentDetailsOtherDate').style.display="table"; */ 
		<%			}if(form.getReceivedBy()!=null){%>
						document.getElementById("receivedBy").value='<%=form.getReceivedBy()%>';
		<%			}if(form.getReasonForCreditNote()!=null){%>
						document.getElementById("reasonForCreditNote").value='<%=form.getReasonForCreditNote()%>';
		<%			}if(form.getPhoneNo()!=null){%>
						document.getElementById("phoneNo").value='<%=form.getPhoneNo()%>';
		<%			}
				}	
			}%>
			/* $("#insertForm").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000}); */
			<%-- added code for displayStatus --%>
			
			<%if(request.getAttribute("displayStatus")!=null && !request.getAttribute("displayStatus").equals("")){%>
			document.getElementById('refundType').value='<%=request.getAttribute("displayStatus")%>';
			<%if(request.getAttribute("displayStatus").equals("CurrentDate")){%>
				document.getElementById('paymentDetailsCurrentDate').style.display="table";
			<%}else if(request.getAttribute("displayStatus").equals("CurrentDateMultiMode")){%>
				document.getElementById('paymentDetailsCurrentDateMultiMode').style.display="table";
			<%}else if(request.getAttribute("displayStatus").equals("OtherDate")){%>
					document.getElementById('paymentDetailsOtherDate').style.display="table";
					document.getElementById('amt2').value=document.getElementById('creditAmt2').value;
			<%}	
		}%>
			
			
		}); 
		
		
		// Patient SFS  
			function GetValueFromChild(id,name,epdId,epdType,epdDate,status) {
				document.getElementById("patientId").value		=	id;
				document.getElementById("episodeId").value		=	epdId;
				document.getElementById("patientName").value	=	name;
			}
		
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#episodeId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchOpenIpdEpisode1",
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
				.append( "<a>" + item.id + "-" + item.episode + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
				.appendTo( ul );
				
			};	
		});
		
		//added function for addPaymentModeRows()  by : uday
		
		function addPaymentModeRows(){
			var mlastRow=document.getElementById('paymentTbl').rows.length-1;
			var tbl = document.getElementById('paymentTbl');
			var lastRow = tbl.rows.length;
			// if there's no header row in the table, then iteration = lastRow + 1
			if(lastRow < 5){
			//if(lastRow < 7){
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				// create a new cell   --0 type of text field
				var cell10 		= 	row.insertCell(0);
				var el0 		= 	document.createElement('SELECT');
				el0.name 		= 	'paymentMode' + iteration;
				el0.id 			= 	'paymentMode' + iteration;
				cell10.align	=	'center'
				el0.className	=	'input_field_mdropdown validate[required]';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el0.options.add(objOption)						
				<% try{
					 Hashtable ht			=	util.getPaymentModeList() ;
					 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					 Integer id				=	0;
					 String desc			=	"";
						for(int i=0;i<listOfIds.size();i++){
							id = Integer.parseInt(listOfIds.get(i).toString());
							desc				= 	ht.get(id).toString(); 
							if(!(desc.equalsIgnoreCase("credit card") || desc.equalsIgnoreCase("debit card"))){%>
								var objOption1 		= 	document.createElement('option') ;  
								objOption1.text		=	"<%=desc%>"; 
								objOption1.value	=	"<%=id%>";
								el0.options.add(objOption1)
		<%					}	
		 				}
					} catch(Exception ex) {
						ex.printStackTrace();
					} 	%>
				el0.onchange	=	function (){paymentModeSelect(this.value,iteration);};				
				cell10.appendChild(el0);
				// create a new cell   --1 text field name
				var cell1 = row.insertCell(1);
				var el1 = document.createElement('input');
					el1.type = 'text';
					el1.name = 'amt' + iteration;
					el1.id = 'amt' + iteration;
					//el1.size = '10';
					el1.className	=	"input_field_small validate[required,custom[amount]]"; 
					el1.style.display='none';
					el1.style.direction='RTL';
					el1.onblur	=	function (){amountBalance(this.value,iteration);};
					//el1.style.display='table';
					cell1.align	=	'center'
					cell1.appendChild(el1);	
				// create a new cell   --2 text field value
				var cell2 = row.insertCell(2);
				var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'holderName' + iteration;
					el2.id = 'holderName' + iteration;
					//el2.size = '40';
					el2.className	=	"input_field_medium validate[required,custom[onlyLetterSp]]";  
					//el2.style.display='table';
					el2.style.display='none';
					cell2.align	=	'center'
					cell2.appendChild(el2);
				// create a new cell   --3 //text filed size  
				var cell3 = row.insertCell(3);
				var el3 = document.createElement('input');
					el3.type = 'text';
					el3.name = 'cardNumber' + iteration;
					el3.id = 'cardNumber' + iteration;
					//el3.size = '16';
					el3.className	=	"input_field_medium validate[required, custom[onlyNumbers,maxSize[16]]]"; 
					//el3.style.display='table';
					el3.style.display='none';
					cell3.align	=	'center'
					cell3.appendChild(el3);	
				// create a new cell   --4 //text field validation 
				var cell14 		= 	row.insertCell(4);
				var el4 		= 	document.createElement('SELECT');
				el4.name 		= 	'bank' + iteration;
				el4.id 			= 	'bank' + iteration;
				el4.className	=	'input_field_mdropdown validate[required]';
				el4.style.display='none';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				cell14.align	=	'center'
				el4.options.add(objOption)
				<% try{
					 Hashtable ht			=	util.getBankList() ;
					 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					 Integer id				=	0;
					 String desc			=	"";
						for(int i=0;i<listOfIds.size();i++){
							id = Integer.parseInt(listOfIds.get(i).toString());
							desc				= 	ht.get(id).toString(); %>
							var objOption1 		= 	document.createElement('option') ;  
							objOption1.text		=	"<%=desc%>"; 
							objOption1.value	=	"<%=id%>";
							el4.options.add(objOption1)
		<% 				}
					} catch(Exception ex) {
						ex.printStackTrace();
					} 	%>																		
				cell14.appendChild(el4);
				// create a new cell   --5 //text field validation 
				var cell15 		= 	row.insertCell(5);
				var el5 		= 	document.createElement('SELECT');
				el5.name 		= 	'cardType' + iteration;
				el5.id 			= 	'cardType' + iteration;
				el5.className	=	'input_field_mdropdown validate[required]';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el5.style.display='none';
				el5.options.add(objOption)
				var objOption1	=	document.createElement('option');
				var objOption2	=	document.createElement('option');
				var objOption3	=	document.createElement('option');
				objOption1.text	=	"VISA"; 
				objOption1.value=	"VISA";
				objOption2.text	=	"GoldCard"; 
				objOption2.value=	"Gold Card";
				objOption3.text	=	"Mastercard"; 
				objOption3.value=	"Master card";
				el5.options.add(objOption1);
				el5.options.add(objOption2)
				el5.options.add(objOption3)	
				cell15.align	=	'center'				
				cell15.appendChild(el5);
				// create a new cell   --6 //text filed size  
				var cell6 = row.insertCell(6);
				var el6 = document.createElement('input');
					el6.type = 'text';
					el6.name = 'batchNo' + iteration;
					el6.id = 'batchNo' + iteration;
					//el6.size = '3';
					el6.className	=	"input_field_medium validate[required]"; 
					//el6.style.display='table';
					el6.style.display='none';
					cell6.align	=	'center'
					cell6.appendChild(el6);
					
				var cell7 = row.insertCell(7);
				var el7 = document.createElement('input');
				el7.type = 'text';
				el7.name = 'approvalNo' + iteration;
				el7.id = 'approvalNo' + iteration;
				el7.className	=	"input_field_medium validate[required]"; 
				el7.style.display='none';
				cell7.align	=	'center'
				cell7.appendChild(el7);	
					
					//create a cell for delete --7
				var cell8 = row.insertCell(8);
				var el8 = document.createElement('img');
				el8.name = 'rowDel' + iteration;
				el8.id = 'rowDel' + iteration;
				el8.src="images/delete.png";
				el8.onclick = function(){deleteRecordFromServicesTable(iteration)};
				cell8.appendChild(el8);
				
					document.getElementById("paymentTblLength").value	=	lastRow;
					//alert(""+document.getElementById("paymentTblLength").value);
			}else{
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Payment Mode', 
					message:  'Can Not Allow More Than 3 Rows ', 
					timeout:   2000 
				});
			}	
		}
		
		// end of the js function addPaymentModeRows by : uday
		
		//added js function for paymentModeSelectInitial
		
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
		//end of the js function 
		
	</script>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>IPD REFUND</h3>    
				</div>
				<form name="insertForm" id="insertForm" action="ipdRefundAction.do" method="post">
					<table width="98%">
						<tbody>
							<tr >
								<td width="12%"  >Episode ID</td>
								<td width="30%" >
								<input type="text" id="episodeId"   name="episodeId" />
								
<!-- 									&nbsp;<a id="afocus" href="javascript:PopupCenter('patientIPDSFS.jsp','111',835,650,'search'); ">
										<img border="0" src="images/icon_sfs.gif" class="icon">
									</a>
									&nbsp; --><input type="submit" name="fetchDetails" value="Search" onClick="return validatePatID('fetchDetails')"/>
								</td>
								<td width="14%"  >Patient ID</td>
								
								<td width="14%" >	<input type="text" id="patientId"  name="patientId" /></td>
								<td width="9%" >Credit Note No.</td>
								<td width="20%" >
									<input type="text" id="creditNoteId"  name="creditNoteId" value="<%=creditNoteNo%>"/>		  
									&nbsp;<input type="submit" name="" value="Search" onClick="return validateCreditNo('fetchCreditNoteNoDetails')"/>			
								</td>
							</tr>
							<tr >
								<td  width="12%">Patient Name </td>
								<td width="30%">        
									<input type="text" id="patientName" readonly="readonly"  name="patientName" />		  </td>
								<td  width="14%">Age</td>
								<td width="14%"><input type="text" id="age" readonly="readonly"  name="age" />
								</td>
								<td  width="9%">Gender</td>
								<td width="20%"><input type="text" id="gender" readonly="readonly"  name="gender" /></td>
							</tr>
							<tr >
								<td rowspan="2">Address</td>
								<td width="30%" rowspan="2">
									<textarea name="address" id="address"  cols="16" readonly="readonly" rows="3"><%=address%></textarea>				   </td>
								<td width="14%">Ref. Doctor</td>
								<td width="14%"><input type="text" id="refDoctor" readonly="readonly"  name="refDoctor"/></td>
								<td  width="9%">Ref. Hospital</td>
								<td width="20%"><input type="text" id="refHospital" readonly="readonly"   name="refHospital"/></td>
							</tr>
							<tr >
								<td width="14%" height="27" >Consulting Dr.</td>
								<td colspan=3>
								<input type="text" id="consultingDr" readonly="readonly"  name="consultingDr" value=""/>
								</td> 
							</tr>        
						</tbody>
					</table>
					<table  id="bill" width="98%">
						<thead>
							<tr align="center">
								<td colspan="10" align="left"><fieldset class="step"><legend>Particulars</legend></fieldset></td>
							</tr>
						</thead>
						<tr >
							<td width="23%">Bill Amount</td>
							<td width="77%"><input type="text" name="totalBillAmount" id="totalBillAmount"  readOnly/></td>
						</tr>
						<tr >
							<td>Discount</td>
							<td><input type = "text" name="totalDiscountAmount" id="totalDiscountAmount"  readOnly/></td>
						</tr>
                   <!-- <tr >
							<td>Returns Amount </td>
							<td><input type="text" name="totalRefundAmount" id="totalRefundAmount"  readOnly/></td>
						</tr> -->
						<tr >
							<td>Net Amount </td>
							<td><input type = "text" name="netAmount" id="netAmount"  readOnly/></td>
						</tr>
						<tr >
							<td>Self-Utilized  Amount</td>
							<td><input type="text" name="selfUtilizedAmount" id="selfUtilizedAmount"   readonly="readOnly"/></td>
						</tr>
						<tr >
							<td>Payer Utilized Amount </td>
							<td><input type="text" name="payerUtilizedAmount" id="payerUtilizedAmount"   readonly="readOnly"/></td>
						</tr>
						<tr >
							<td>Patient Paid Amount </td>
							<td><input type="text" name="patientPaidAmount" id="patientPaidAmount"  readonly="readOnly"/></td>
						</tr>
						<tr >
							<td height="15">Due Amount </td>
							<td><input type="text" name="totalDueAmount" id="totalDueAmount"   readonly="readOnly"/></td>
						</tr>
						<tr >
							<td height="15">Credit Amount Given</td>
							<td><input type="text" name="creditAmt2" id="creditAmt2"  readonly="readOnly"/></td>
						</tr>
						<tr >
							<td height="15">Total Due Amount </td>
							<% 	double totalDueAmt = 0.00;
								double creditAmt=0.00;
								double totCredtAmt	= 0.00;
								String readOnly = "";
								if(form.getCreditNoteAmount()!=null){
									readOnly = "readOnly";
									creditAmt= form.getCreditNoteAmount();
								}
								totalDueAmt = totDue +creditAmt;
								if(totalDueAmt<0){
									totCredtAmt = -(totalDueAmt);
								}else{
									totCredtAmt = totalDueAmt;
								}
								%>
							<td><input type="text" name="totalDueAmt" id="totalDueAmt" value="<%=df.format(totalDueAmt)%>"  readonly="readOnly"/></td>
						</tr>
					</table >
					
					<!--  start of the payment mode code for ipd-refund -->
					<!--  author: uday shankar. S -->
						<%if(request.getAttribute("payModeDetails")!=null){
					ArrayList<MultiModePaymentDetailsTbl>	modeList	=(ArrayList<MultiModePaymentDetailsTbl>)request.getAttribute("payModeDetails");%>
				<table  id="paymentDetailsCurrentDate" style="display:none" width="100%">					
					<%for(MultiModePaymentDetailsTbl bean:modeList){
					%>
						<%if(bean.getMasterPaymentModeTbl()!=null){
						  if(bean.getMasterPaymentModeTbl().getPaymentModeId()==1001){%>
							<tr>
						<td colspan="6">
							<table width="100%" border="0" id="paymentTbl">	
									<tr align="center">
									<td colspan="11" align="left"><fieldset class="step"><legend>Refund Mode Details</legend></fieldset></td>
									</tr>							
									<tr class="hder">
										<td width="12%">Payment Mode<span class="mandatory">*</span></td>
										<td width="5%">Amount<span class="mandatory">*</span></td>
										<td width="12%">Card Holder Name<span class="mandatory">*</span></td>
										<td width="12%">Card Number<span class="mandatory">*</span></td>
										<td width="8%">Bank<span class="mandatory">*</span></td>
										<td width="8%">Card Type<span class="mandatory">*</span></td>
										<td width="8%">Batch Number<span class="mandatory">*</span></td>
										<td width="8%">Approval No<span class="mandatory">*</span></td>
										<td width="8%">Delete</td>
									</tr>
								<tr>
									<td align="center">
										<select name="paymentMode2" id="paymentMode2" onChange="paymentModeSelectInitial()" class="input_field_mdropdown validate[required]">
											<option  value="" >Select</option>
												<% try{
													 Hashtable ht			=	util.getPaymentModeList() ;
													 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
													 Integer id				=	0;
													 String desc			=	"";
													 for(int i=0;i<listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if(desc.equalsIgnoreCase("cash")){%>
															<option value="<%=id%>"  selected="selected"> <%=desc%></option>
														<%}
														else if(!(desc.equalsIgnoreCase("") || desc.equalsIgnoreCase(""))){%>
															<option value="<%=id%>" > <%=desc%></option>
														<%}
														%>
															
												  <% }	
												}catch(Exception ex){
													ex.printStackTrace();
												} %>	
										</select>
									</td>
									<td align="center"><input type="text" maxlength="10" name="amt2" id="amt2" style="direction:RTL;" class="input_field_small validate[required,custom[amount]]" value="" style="display:table"/></td>
									<td align="center"><input type="text" maxlength="10" name="holderName2" id="holderName2" class="input_field_medium validate[required,custom[onlyLetterSp]]" style="display:none"/></td>
									<td align="center"><input type="text" name="cardNumber2" id="cardNumber2" class="input_field_medium validate[required, custom[onlyNumbers,maxSize[16]]]" style="display:none"/></td>
									<td align="center"><select id="bank2" name="bank2" class="input_field_mdropdown validate[required]" style="display:none">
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
									<td align="center"><select id="cardType2" name="cardType2" class="input_field_mdropdown validate[required]" style="display:none">
											<option value="" >Select</option>
											<option value="VISA" >VISA</option>
											<option value="GoldCard" >Gold Card</option>
											<option value="Mastercard" >Master card</option>
										</select>
									</td>
									<td align="center"><input type="text" name="batchNo2" id="batchNo2" class="input_field_medium validate[required]" style="display:none"/></td>
									<td align="center"><input type="text" name="approvalNo2" id="approvalNo2" class="input_field_medium validate[required]" style="display:none"/></td>
									<td align="center"></td>
								</tr>
							</table>	
							<table>	
								<tr id="PaymentModeAddButtonId" style="display:table;">
									<td colspan="4" align="right">
										<input type="button" id="btnAdd" value="Add Row" onClick="addPaymentModeRows()">
									</td>
								</tr>	
							</table>
						</td>
					</tr>
						<%}else if(bean.getMasterPaymentModeTbl().getPaymentModeId()!=1001){%>
									<td align="center"><input type="text" maxlength="10" name="holderName2" id="holderName2" readonly value="<%=bean.getCardHolderName()%>"/></td>
									<td align="center"><input type="text" name="cardNumber2" id="cardNumber2" readonly value="<%=bean.getCardNo()%>"/></td>
									<td align="center"><select id="bank2" name="bank2" readonly/>
											<option value="" >Select</option>
											<%
											try {
												Hashtable ht = util.getBankList();
												ArrayList listOfIds = (ArrayList) ht.get("Ids");
												int id = 0;
												String desc = "";
												for (int i = 0; i < listOfIds.size(); i++) {
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if(bean.getMasterBankTbl()!=null && id== bean.getMasterBankTbl().getBankId()){%>
														<option  value="<%=id%>" selected><%=desc%></option>
													<%}else{%>
														<option  value="<%=id%>"><%=desc%></option>
													<%}%>
									<%			}
											} catch (Exception ex) {
												ex.printStackTrace();
											}%>
										</select>
									</td>
									<td align="center"><select id="cardType2" name="cardType2" readonly>
											<option value="" >Select</option>
											<%if("VISA".equals(bean.getCardType())){%>
												<option value="VISA" selected >VISA</option>
											<%}else{%>
												<option value="VISA" >VISA</option>
											<%}if("GoldCard".equals(bean.getCardType())){%>
												<option value="GoldCard" selected>Gold Card</option>
											<%}else{%>
												<option value="GoldCard" >Gold Card</option>
											<%}if("Mastercard".equals(bean.getCardType())){%>
												<option value="Mastercard" selected>Master card</option>
											<%}else{%>
												<option value="Mastercard" >Master card</option>
											<%}%>
										</select>
									</td>
									<td align="center"><input type="text" name="batchNo2" id="batchNo2" readonly value="<%=bean.getBatchNo()%>"/></td>
									<td align="center"><input type="text" name="approvalNo2" id="approvalNo2" readonly value="<%=bean.getApprovalNo()%>"/></td>
							<%}
						}%>
						</tr>
					<%}%>
				</table>
				<table id="paymentDetailsCurrentDateMultiMode" style="display:none" width="100%">
					<thead>
						<tr>
							<td colspan="10" id=th1 align="left"><fieldset class="step"><legend>Refund Mode Details</legend></fieldset></td>
						</tr>
					</thead>
					<%int k=1;
						for(MultiModePaymentDetailsTbl bean:modeList){
					%>
						<tr >
						<%if(bean.getMasterPaymentModeTbl()!=null){
							k++;
						%>
							<td width="23%" align="right"><%=bean.getMasterPaymentModeTbl().getPaymentModeDesc()%></td>
							<td width="77%"><input type="text" id="amt<%=k%>" name="amt<%=k%>" class="input_field_medium" readOnly value="<%=bean.getAmount()%>"/></td>
							<td width="77%"><input type="hidden" id ="paymentMode<%=k%>" name="paymentMode<%=k%>" class="input_field_medium" value="<%=bean.getMasterPaymentModeTbl().getPaymentModeId()%>" /></td>
						<%if(bean.getMasterPaymentModeTbl().getPaymentModeId()!=1001){%>
								<td align="center"><input type="text" maxlength="10" name="holderName<%=k%>" id="holderName<%=k%>" readonly value="<%=bean.getCardHolderName()%>"/></td>
								<td align="center"><input type="text" name="cardNumber<%=k%>" id="cardNumber<%=k%>" readonly value="<%=bean.getCardNo()%>"/></td>
								<td align="center"><select id="bank<%=k%>" name="bank<%=k%>" readonly />
										<option value="" >Select</option>
										<%
										try {
											Hashtable ht = util.getBankList();
											ArrayList listOfIds = (ArrayList) ht.get("Ids");
											int id = 0;
											String desc = "";
											for (int i = 0; i < listOfIds.size(); i++) {
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(bean.getMasterBankTbl()!=null && id== bean.getMasterBankTbl().getBankId()){%>
													<option  value="<%=id%>" selected><%=desc%></option>
												<%}else{%>
													<option  value="<%=id%>"><%=desc%></option>
												<%}%>
									<%		}
										} catch (Exception ex) {
											ex.printStackTrace();
										}%>
									</select>
								</td>
									<td align="center"><select id="cardType<%=k%>" name="cardType<%=k%>" readonly>
											<option value="" >Select</option>
											<%if("VISA".equals(bean.getCardType())){%>
												<option value="VISA" selected >VISA</option>
											<%}else{%>
												<option value="VISA" >VISA</option>
											<%}if("GoldCard".equals(bean.getCardType())){%>
												<option value="GoldCard" selected>Gold Card</option>
											<%}else{%>
												<option value="GoldCard" >Gold Card</option>
											<%}if("Mastercard".equals(bean.getCardType())){%>
												<option value="Mastercard" selected>Master card</option>
											<%}else{%>
												<option value="Mastercard" >Master card</option>
											<%}%>
										</select>
									</td>
								<td align="center"><input type="text" name="batchNo<%=k%>" id="batchNo<%=k%>" readonly value="<%=bean.getBatchNo()%>"/></td>
								<td align="center"><input type="text" name="approvalNo<%=k%>" id="approvalNo<%=k%>" readonly value="<%=bean.getApprovalNo()%>"/></td>
							<%}
						}%>
						</tr>
					<%}%>
				</table>
				<input type="hidden" id='modeLength' name='modeLength' value='<%=k%>'/>
					
				<%}%>
							
				<!-- start of the paymentDetailsOtherDate -->
					
				 
				<!-- end of the table for paymentDetailsOtherDate.. -->
				
				
					<!--  end of the payment mode code for ipd-refund -->
					
					
					<table  id="bill" width="98%">
						<thead>
							<tr align="center">
								<td colspan="10" align="left"><fieldset class="step"><legend>Details</legend></fieldset></td>
							</tr>
						</thead>
						<tr >
							<td>Credit Amount </td>
							<td><input type="text" name="creditNoteAmount" id="creditNoteAmount" value="<%=df.format(totCredtAmt)%>" class="input_field_medium validate[optional,custom[amount]]"  <%=readOnly%>  /></td>
							<td >Cash Received By</td>
							<td><input type="text" name="receivedBy" id="receivedBy"  <%=readOnly%> maxlength="40" /></td>
						</tr>
						<tr ><td width="23%">Reason for giving credit note </td>
							<td >
								<textarea name="reasonForCreditNote" id="reasonForCreditNote" cols="30" rows="3" maxlength="100" onkeyup="return ismaxlength(this)" <%=readOnly%> ></textarea>
							</td>
							<td width="20%" >Phone No.</td>
							<td width="30%"><input type="text" name="phoneNo" id="phoneNo" class="input_field_medium validate[optional,custom[integer],minSize[10],maxSize[10]]"  <%=readOnly%> /></td>	
						</tr>
					</table>
				<table  id="paymentDetailsOtherDate"  width="100%">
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
					
										
					<table  id="bill" width="98%">
						<tr > 
							<td colspan="2">
								<div align="right">
									<input type="hidden" id="tempId" name="tempId"  /> 
									<input type="submit" value="Save" id="save" class="addPointerEvents" onclick="return saveValidations('saveCreditNote');">
									<input type="submit" value="Print" id="print" name="print" disabled onclick="set('print');">
									<input type="submit" value="Reset" id="reset" onclick="set('reset');">
									<input type="hidden" id="dispatch" name="dispatch" /> 
									<input type="hidden" name="refundType" id="refundType" />  <!-- added hidden field for RefundType  -->
									<input type="hidden" id="paymentTblLength" name="paymentTblLength" value="2"> <!-- added hidded field for the paymentTableLength-->
									<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								</div>
							</td>    
						</tr>
					</table>
				</form>	
			</div>	
		</div>
	</body>