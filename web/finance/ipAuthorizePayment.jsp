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
<jsp:useBean id="form1" class="com.cgsl.neura.bean.PaymentDetailsTbl" scope="page" />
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
		 $('#chequeDate').datepicker({ 
				minDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true
		});
	});
	<%
		TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);
		ArrayList<PaymentDetailsTbl> forms = new ArrayList<PaymentDetailsTbl>();
		if (request.getAttribute("FormBean") != null) {
		 forms = (ArrayList<PaymentDetailsTbl>) request.getAttribute("FormBean");
		}
	%>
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
			String patId="";
			String epdId="";
			String fName="";
			String lName="";
			String mName="";
			String dob="";
			String gender="";
			String name="";
			String refDoc="";
			String refHos="";
			String age="";
			String episodeType="";
			String authorizeHeaderId="";
			double authAmt=0.00;
			double postBillDiscAmt=0.00;
			double paidAmt=0.00;
			double due=0.00;
			if (request.getAttribute("FormBean") != null) {
				forms = (ArrayList<PaymentDetailsTbl>) request.getAttribute("FormBean");
				
				for(PaymentDetailsTbl form:forms){
					patId=form.getPatientDetailsTbl().getPatientId();%>
					document.getElementById('patClear').disabled=true;	
		<%			if(form.getPatientDetailsTbl().getFirstName()!=null && !form.getPatientDetailsTbl().getFirstName().equals("")){	
						//System.out.println("/////////////////////////////////////////////////////");
						fName=form.getPatientDetailsTbl().getFirstName();
					}
					if(form.getPatientDetailsTbl().getLastName()!=null && !form.getPatientDetailsTbl().getLastName().equals("")){
						lName=form.getPatientDetailsTbl().getLastName();
					}
					if(form.getPatientDetailsTbl().getDob()!=null){
						dob=form.getPatientDetailsTbl().getDob().toString();
					}
					if(form.getPatientDetailsTbl().getMasterGenderTbl()!=null){
						gender=form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
					}
					if(form.getAuthorizeHeaderTbl()!=null){
					authorizeHeaderId = form.getAuthorizeHeaderTbl().getAuthorizeHeaderId();
				}
				if(form.getAuthorizeAmount()!=null){
					authAmt=authAmt+form.getAuthorizeAmount();
					//due=form.getAuthorizeAmount();
				}
				if(form.getDiscountAmount()!=null){
					postBillDiscAmt=form.getDiscountAmount();
				}
				paidAmt=form.getAmtPaid();
				due=due+form.getPayingAmount();
				
				age=form.getAge();
				//System.out.println("age-----"+age);
				if(form.getEpisodeDetailsTbl()!=null){
					epdId=form.getEpisodeDetailsTbl().getEpisodeId();
					if(form.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null ){
						name=form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+form.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
					}
					if(form.getEpisodeDetailsTbl().getRefDoctor()!=null){
						if(form.getEpisodeDetailsTbl().getMasterReferralSourceTbl()!=null && form.getEpisodeDetailsTbl().getMasterReferralSourceTbl().getReferralSourceId()==1004){
						refDoc=form.getEpisodeDetailsTbl().getRefDoctor();
					}else{
					}
						
					}
					if(form.getEpisodeDetailsTbl().getRefHospital()!=null){
						refHos=form.getEpisodeDetailsTbl().getRefHospital();
					}
					episodeType = form.getEpisodeDetailsTbl().getEpisodeType();
				}
				}
				
				%>
				// *** for displaying credit card automatically by sunayana mehar ***
				$('#patientId').attr('readonly', true);
				//document.getElementById('paymentMode2').value = 1002;
				paymentModeSelectInitial();
				//changeMandotory(1002);
		<%	}%>
		
		}
		$(document).ready(function(){ 
			$("#outpatient").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
		});
		
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchEpisodesByPatientForIP",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 500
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
				.append( "<a>" + item.id + " - " + item.name + " - " + item.gender+ " - " + item.age+" - " + item.mobile+" - "+item.episode+" - "+item.openDate+"</a>" )
				.appendTo( ul );
				
			};	
			
		});
		
	  function WithoutLogoPrint(){
		  <%if(request.getAttribute("patRecIdList")!=null){
				String id = request.getAttribute("patRecIdList").toString(); %>
				printWithoutLogoFile('<%=id%>');
			<%	}  %>	
		  
	  }
	  function printWithoutLogoFile(receiptId){
		  window.open("Prints/Payment"+receiptId+"withoutLogo.pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
		  window.focus();
	  }	
		function set(target){ 
			$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 8000)
			document.authorize.dispatch.value=target; 
		}
		
		function resetServiceValue(){
			document.getElementById("patientId").value='';
			document.getElementById("patientId").readOnly=false;
			//document.getElementById("episodeId").value='';
			//document.getElementById("episodeId").readOnly=false;
		}
		
		function mandatory(){
			//$("#paymentMode").removeClass("validate[required]");
			$("#payingAmount").removeClass("validate[required,custom[amount]]");
		}
	
		function payAmount(i){
			var temp	=	parseFloat(document.getElementById("payAmt"+i).value)
			var paying	=	parseFloat(document.getElementById("payingAmount").value)
			if(document.getElementById("pay"+i).checked){
				document.getElementById("payingAmount").value	=	paying	+ temp;
			}else{
				document.getElementById("payingAmount").value	=	paying	- temp;
			}
			document.getElementById("amt2").value		=	parseFloat(document.getElementById("payingAmount").value);
		}
		
		function checkBalance(){
		var payingAmt	=	parseFloat(document.getElementById("payingAmount").value);
		var tbl 		= 	document.getElementById('paymentTbl');
		var lastRow 	= 	tbl.rows.length;
		var totalAmt	=	0.0;
		for(var i=2;i<lastRow;i++){
			if(document.getElementById("amt"+i).value != ""){
				totalAmt	=	totalAmt+parseFloat(document.getElementById("amt"+i).value);
			}
		}
		//alert(totalAmt+""+payingAmt)
		if(payingAmt != totalAmt){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'PAYMENT', 
				message:  'Amount not match in payment mode', 
				timeout:   2000 
			});
			return false;
		}else{
			return true;
		}
	}
		
/* 			function validation() {  
			var pid=document.getElementById("patientId").value; 
			var pmode=document.getElementById("paymentMode").value; 
			if(pid=="") { 
				alert("Please enter patientId"); 
				document.getElementById("patientId").focus(); 
				return false;
			} else if(pmode=="") {
				alert("Select payment mode"); 
				document.getElementById("paymentMode").focus(); return false; 
			} else if(document.getElementById("payingAmount").value=="0.0") { 
				alert("Please select check box"); 
				document.getElementById("payingAmount").focus(); 
				return false; 
			}
		} */
		 
		function printFile1(recId){
			//alert(""+recId)
			var str	=	recId.split("@")
			for(var i=0;i<str.length;i++){
				var wind1="";
				wind1 = window.open("Prints/Payment"+str[i]+".pdf","Report"+i,"toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				// window.print("Prints/PatientReport"+patientId+".pdf");
				//wind1.window.focus();
			}
		}
		$(document).ready(function(){
			<%if(request.getAttribute("patRecIdList")!=null){
				System.out.println("////////////////////"+request.getAttribute("patRecIdList"));
				String id = request.getAttribute("patRecIdList").toString(); %>
				printFile1('<%=id%>');
	<%		}  %>		
			$("#authorize").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
		});
		
		
	function addPaymentModeRows(){
		var mlastRow=document.getElementById('paymentTbl').rows.length-1;
		var tbl = document.getElementById('paymentTbl');
		var lastRow = tbl.rows.length;
		// if there's no header row in the table, then iteration = lastRow + 1
		if(lastRow < 5){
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
						desc				= 	ht.get(id).toString(); %>
						var objOption1 		= 	document.createElement('option') ;  
						objOption1.text		=	"<%=desc%>"; 
						objOption1.value	=	"<%=id%>";
						el0.options.add(objOption1)
	<% 				}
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
			el5.className	=	'input_field_mdropdown validate[optional]';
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
			el6.className	=	"input_field_medium validate[optional]"; 
			//el6.style.display='table';
			el6.style.display='none';
			cell6.align	=	'center'
			cell6.appendChild(el6);
				
			var cell7 = row.insertCell(7);
			var el7 = document.createElement('input');
			el7.type = 'text';
			el7.name = 'approvalNo' + iteration;
			el7.id = 'approvalNo' + iteration;
			el7.className	=	"input_field_medium validate[optional]"; 
			el7.style.display='none';
			cell7.align	=	'center'
			cell7.appendChild(el7);	
			document.getElementById("paymentTblLength").value	=	lastRow;
				//alert(""+document.getElementById("paymentTblLength").value);
			//added code for cheque/neft R.no
			var cell8= row.insertCell(8);
			var el8=document.createElement("input");
			el8.type='text';
			el8.name='chequeDate'+ iteration;
			el8.id='chequeDate'+ iteration;
			el8.className="input_field_medium validate[required, text-input datepicker]";
			el8.style.display='none';
			cell8.align='center';
			cell8.appendChild(el8);
			
			//added code for cheque/neft R.no
			var cell9= row.insertCell(9);
			var el9=document.createElement("input");
			el9.type='text';
			el9.name='chequeNeftRno'+ iteration;
			el9.id='chequeNeftRno'+ iteration;
			el9.className="input_field_medium validate[required]";
			el9.style.display='none';
			cell9.align='center';
			cell9.appendChild(el9);
											
			//added code for remarks
			var cell10= row.insertCell(10);
			var el10=document.createElement("input");
			el10.type='text';
			el10.name='remarks'+ iteration;
			el10.id='remarks'+ iteration;
			el10.className="input_field_medium validate[optional]";
			el10.style.display='none';
			cell10.align='center';
			cell10.appendChild(el10);
			//dynamicCal(iteration);
			
			//create a cell for delete --7
			var cell11 = row.insertCell(11);
			var el11 = document.createElement('img');
			el11.name = 'rowDel' + iteration;
			el11.id = 'rowDel' + iteration;
			el11.src="images/delete.png";
			el11.onclick = function(){deleteRecordFromServicesTable(iteration)};
			cell11.appendChild(el11);
			dynamicCal(iteration);
			document.getElementById("paymentTblLength").value	=	lastRow;
			
		}else{
			jQuery.blockUI({ 
				theme:     true, 
				title:    'Pyament Mode', 
				message:  'Can Not Allow More Than 3 Rows ', 
				timeout:   2000 
			});
		}	
	}

	function paymentModeSelect(value,iteration){
		if(document.getElementById("paymentMode"+iteration).value=='1001'){
			document.getElementById("amt"+iteration).style.display="table";
			document.getElementById("holderName"+iteration).style.display="none";
			document.getElementById("cardNumber"+iteration).style.display="none";
			document.getElementById("bank"+iteration).style.display="none";
			document.getElementById("cardType"+iteration).style.display="none";
			document.getElementById("batchNo"+iteration).style.display="none";
			document.getElementById("approvalNo"+iteration).style.display="none";
			document.getElementById("chequeDate"+iteration).style.display="none";
			document.getElementById("chequeNeftRno"+iteration).style.display="none";
			document.getElementById("remarks"+iteration).style.display="none"; 
			document.getElementById("rowDel"+iteration).style.display="table";
		}else if(document.getElementById("paymentMode"+iteration).value=='1002' || document.getElementById("paymentMode"+iteration).value=='1003'){
			document.getElementById("amt"+iteration).style.display="table";
			document.getElementById("holderName"+iteration).style.display="table";
			document.getElementById("cardNumber"+iteration).style.display="table";
			document.getElementById("bank"+iteration).style.display="table";
			document.getElementById("cardType"+iteration).style.display="table";
			document.getElementById("batchNo"+iteration).style.display="table";
			document.getElementById("approvalNo"+iteration).style.display="table";
			document.getElementById("chequeDate"+iteration).style.display="table";
			document.getElementById("chequeNeftRno"+iteration).style.display="none";
			document.getElementById("remarks"+iteration).style.display="none"; 
			document.getElementById("rowDel"+iteration).style.display="table";
		}else if(document.getElementById("paymentMode"+iteration).value=='1004'){
			document.getElementById("amt"+iteration).style.display="table";
			document.getElementById("holderName"+iteration).style.display="none";
			document.getElementById("cardNumber"+iteration).style.display="none";
			document.getElementById("bank"+iteration).style.display="table";
			document.getElementById("cardType"+iteration).style.display="none";
			document.getElementById("batchNo"+iteration).style.display="none";
			document.getElementById("approvalNo"+iteration).style.display="none";
			document.getElementById("chequeDate"+iteration).style.display="table";
			document.getElementById("chequeNeftRno"+iteration).style.display="table";
			document.getElementById("remarks"+iteration).style.display="table";
			document.getElementById("rowDel"+iteration).style.display="table";
		}else if(document.getElementById("paymentMode"+iteration).value=='1008'){
			document.getElementById("amt"+iteration).style.display="table";
			document.getElementById("holderName"+iteration).style.display="none";
			document.getElementById("cardNumber"+iteration).style.display="none";
			document.getElementById("bank"+iteration).style.display="none";
			document.getElementById("cardType"+iteration).style.display="none";
			document.getElementById("batchNo"+iteration).style.display="none";
			document.getElementById("approvalNo"+iteration).style.display="none";
			document.getElementById("chequeDate"+iteration).style.display="table";
			document.getElementById("chequeNeftRno"+iteration).style.display="none";
			document.getElementById("remarks"+iteration).style.display="table";
			document.getElementById("rowDel"+iteration).style.display="table";
		}else if(document.getElementById("paymentMode"+iteration).value=='1006'){
			document.getElementById("amt"+iteration).style.display="table";
			document.getElementById("holderName"+iteration).style.display="none";
			document.getElementById("cardNumber"+iteration).style.display="none";
			document.getElementById("bank"+iteration).style.display="none";
			document.getElementById("cardType"+iteration).style.display="none";
			document.getElementById("batchNo"+iteration).style.display="none";
			document.getElementById("approvalNo"+iteration).style.display="none";
			document.getElementById("chequeDate"+iteration).style.display="none";
			document.getElementById("chequeNeftRno"+iteration).style.display="none";
			document.getElementById("remarks"+iteration).style.display="table";
			document.getElementById("rowDel"+iteration).style.display="table";	
		}else{
			document.getElementById("amt"+iteration).style.display="table";
			document.getElementById("holderName"+iteration).style.display="none";
			document.getElementById("cardNumber"+iteration).style.display="none";
			document.getElementById("bank"+iteration).style.display="none";
			document.getElementById("cardType"+iteration).style.display="none";
			document.getElementById("batchNo"+iteration).style.display="none";
			document.getElementById("approvalNo"+iteration).style.display="none";
			document.getElementById("chequeDate"+iteration).style.display="none";
			document.getElementById("chequeNeftRno"+iteration).style.display="none";
			document.getElementById("remarks"+iteration).style.display="table"; 
			document.getElementById("rowDel"+iteration).style.display="table";
		}
	}
	
	function paymentModeSelectInitial(){
		if(document.getElementById("paymentMode2").value=='1001' ){
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("chequeDate").style.display="none";
			document.getElementById("chequeNeftRno").style.display="none";
			document.getElementById("remarks").style.display="none"; 
		}else if(document.getElementById("paymentMode2").value=='1002' || document.getElementById("paymentMode2").value=='1003'){
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="table";
			document.getElementById("cardNumber2").style.display="table";
			document.getElementById("bank2").style.display="table";
			document.getElementById("cardType2").style.display="table";
			document.getElementById("batchNo2").style.display="table";
			document.getElementById("approvalNo2").style.display="table";
			document.getElementById("chequeDate").style.display="table";
			document.getElementById("chequeNeftRno").style.display="none";
			document.getElementById("remarks").style.display="none"; 
		}else if(document.getElementById("paymentMode2").value=='1004' || document.getElementById("paymentMode2").value=='1005'){
			//alert('cheque');
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="table";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("chequeDate").style.display="table";
			document.getElementById("chequeNeftRno").style.display="table";
			document.getElementById("remarks").style.display="table";
	
		}else if(document.getElementById("paymentMode2").value=='1008' ){
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("chequeDate").style.display="table";
			document.getElementById("chequeNeftRno").style.display="none";
			document.getElementById("remarks").style.display="table";
		}else if(document.getElementById("paymentMode2").value=='1006' ){
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("chequeDate").style.display="none";
			document.getElementById("chequeNeftRno").style.display="none";
			document.getElementById("remarks").style.display="table";
		}
		else{
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("chequeDate").style.display="none";
			document.getElementById("chequeNeftRno").style.display="none";
			document.getElementById("remarks").style.display="table"; 
		}		
	}
	//varshini
	function deleteRecordFromServicesTable(index) {
		document.getElementById('rowDel' + index).onclick			=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Delete?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: 'auto', resizable: false,
				buttons: {
					No: function () {
						$(this).dialog("close");
						document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
					},
					Yes: function () {
						var length=document.getElementById('paymentTbl').rows.length-1;
						document.getElementById("paymentTbl").deleteRow(index);
						for(var i=index+1;i<=length;i++) {
							(function(i) {
								var j	=	i-1;
								document.getElementById('paymentMode'+i).id			=	'paymentMode' + j;
								document.getElementById('paymentMode'+j).name		=	'paymentMode' + j;
								document.getElementById('paymentMode'+j).onchange 	= 	function() { paymentModeSelect(this.value,j)};
								document.getElementById('amt'+i).id					=	'amt' + j;
								document.getElementById('amt'+j).name				=	'amt' + j;
								document.getElementById('holderName' + i).id		=	'holderName' + j;
								document.getElementById('holderName' + j).name		=	'holderName' + j;
								document.getElementById('cardNumber' + i).id		=	'cardNumber' + j;
								document.getElementById('cardNumber' + j).name		=	'cardNumber' + j;
								document.getElementById('bank' + i).id				=	'bank' + j;
								document.getElementById('bank' + j).name			=	'bank' + j;
								document.getElementById('cardType' + i).id			=	'cardType' + j;
								document.getElementById('cardType' + j).name		=	'cardType' + j;
								document.getElementById('approvalNo' + i).id		=	'approvalNo' + j;
								document.getElementById('approvalNo' + j).name		=	'approvalNo' + j;
								document.getElementById('tid' + i).id		=	'tid' + j;
								document.getElementById('tid' + j).name		=	'tid' + j;
								document.getElementById('chequeDate'+i).id			=	'chequeDate' + j;
								document.getElementById('chequeDate'+j).name		=	'chequeDate' + j;
								document.getElementById('batchNo' + i).id			=	'batchNo' + j;
								document.getElementById('batchNo' + j).name			=	'batchNo' + j;
								document.getElementById('rowDel' + i).id			=	'rowDel' + j;
								document.getElementById('rowDel' + j).name			=	'rowDel' + j;
								document.getElementById('rowDel' + j).onclick		=	function(){deleteRecordFromServicesTable(j)};
							}(i));	
						}
						document.getElementById('paymentTblLength').value		=	length-1;
						if(document.getElementById('paymentTblLength').value == 0) {
							//document.getElementById("serviceTbl").deleteRow(0);
							document.getElementById("paymentTbl").style.display ="none";
						}
						$(this).remove();
					}
				},
				close: function (event, ui) {
					$(this).remove();
					if(document.getElementById('paymentTblLength').value != 0){
						document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
					}
				}
			});
	}
	function changeMandatory(value){
		if(value==1002 ){	
		
			$('#remarks2').toggleClass("validate[optional]");
		}else{
			$('#remarks2').addClass("validate[optional]");
		}
		
		if(value==1004 || value==1005){
			//alert(value);
			$('#amt2').addClass("validate[required,custom[amount]]");
			$('#holderName2').addClass("validate[optional,custom[onlyLetterSp]]");
			$('#cardNumber2').addClass("validate[optional, custom[onlyNumbers,maxSize[16]]]");
			$('#bank2').addClass("validate[optional]");
			$('#cardType2').addClass("validate[optional]");
			$('#batchNo2').addClass("validate[optional]");
			$('#approvalNo2').addClass("validate[optional]");
			$('#chequeDate2').addClass("validate[required,text-input datepicker]");
			$('#chequeNeftRno2').addClass("validate[required,maxSize[9]]");
			$('#tid2').removeClass("validate[optional, custom[onlyNumbers,minSize[3]]]");
		}
		else if(value==1002 || value==1003 ){
			//alert(value);
			//$('#amt').show();
			$('#amt2').addClass("validate[required,custom[amount]]");
			$('#holderName2').addClass("validate[required,custom[onlyLetterSp]]");
			$('#cardNumber2').addClass("validate[required, custom[onlyNumbers,maxSize[16]]]");
			$('#bank2').addClass("validate[required]");
			$('#cardType2').addClass("validate[optional]");
			$('#batchNo2').addClass("validate[optional]");
			$('#approvalNo2').addClass("validate[optional,custom[onlyNumbers,minSize[1],maxSize[10]]]");
			$('#chequeDate2').addClass("validate[required, text-input datepicker]");
			$('#chequeNeftRno2').addClass("validate[optional]");
			$('#remove').addClass("validate[optional]");
			$('#tid2').addClass("validate[optional, custom[onlyNumbers,minSize[3]]]");
		}
		else if(value==1001 || 1007){
			//alert(value);
			//$('#amt').show();
			$('#amt2').addClass("validate[required,custom[amount]]");
			//$('#holderName2').addClass("validate[optional,custom[onlyLetterSp]]");
			//$('#cardNumber2').addClass("validate[optional, custom[onlyNumbers,maxSize[16]]]");
			//$('#bank2').addClass("validate[optional]");
			//$('#cardType2').addClass("validate[optional]");
			//$('#batchNo2').addClass("validate[optional]");
			//$('#approvalNo2').addClass("validate[optional]");
			//$('#chequeDate2').addClass("validate[required, text-input datepicker]");
			//$('#chequeNeftRno2').addClass("validate[optional]");
			//$('#remove').addClass("validate[optional]");
			//$('#tid2').removeClass("validate[optional, custom[onlyNumbers,minSize[10],maxSize[10]]]");
		}
		else if(value==1006){
			//alert(value);
			//$('#amt').show();
			$('#amt2').addClass("validate[required,custom[amount]]");
			$('#remarks2').addClass("validate[required]");
			
		}
	}

	function amountBalance(value,iteration){
		var tbl = document.getElementById('paymentTbl');
		var lastRow = tbl.rows.length;
		var amt=0.00;
var payingAmt	=	parseFloat(document.getElementById("payingAmount").value);
		for(var i=3;i<lastRow;i++){
			//alert("i---"+i);
			if(payingAmt>0){
					if(document.getElementById("amt"+i).value !=''){
						amt	=	amt	+	parseFloat(document.getElementById("amt"+i).value);
					}
					var remain		=	payingAmt	-	amt;
					if(remain >0){
						document.getElementById("amt2").value	=	remain;
					}else{
						document.getElementById("amt2").value	=	0.00;
					}
			}else{
					jQuery.blockUI({ 
								theme:     true, 
								title:    'Authencate', 
								message:  'Please Enter Paying Amount', 
								timeout:   2000 
							});
					document.getElementById("amt"+i).value	=	0.00;
				}	
			
		}
	}
	
	function checkBalance(){
		var payingAmt	=	parseFloat(document.getElementById("payingAmount").value);
		var dueAmount	=	parseFloat(document.getElementById("dueAmount").value);
		if(payingAmt>dueAmount){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'PAYMENT', 
				message:  'Paying Amount should be less than or equal to Due Amount', 
				timeout:   2000 
			});
			document.getElementById("payingAmount").value = "0.00";
			return false;
		}else{
			var tbl 		= 	document.getElementById('paymentTbl');
			var lastRow 	= 	tbl.rows.length;
			var totalAmt	=	0.0;
			for(var i=2;i<lastRow;i++){
				if(document.getElementById("amt"+i).value != ""){
					totalAmt	=	totalAmt+parseFloat(document.getElementById("amt"+i).value);
				}
			}
			if(payingAmt != totalAmt){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'PAYMENT', 
					message:  'Amount not match in payment mode', 
					timeout:   2000 
				});
				return false;
			}else{
				if(payingAmt <= 0){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'PAYMENT', 
						message:  'Amount should be greater than zero', 
						timeout:   2000 
					});
					return false;
				}
				return true;
			}
		}
	}
	function outs(){
			var pay 		= document.getElementById("payingAmount").value;
			document.getElementById("amt2").value = pay;
		}
	function removeValidation(){
		var payingAmt=document.getElementById("payingAmount").value;
		if(payingAmt!="" && payingAmt!=null){
			document.getElementById("payingAmount").value="";
		}else{
			$('#authorize')[0].submit();
		}
			
		}	
	</script>
</head>
<body >
	<div id="content">            
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>Authorization</h3>    
			</div>
			<FORM name="authorize" id="authorize" action="ipAuthorizeBillingAction.do" method="post">
				<table width="100%" border="0">
					<tr>
						<td colspan="2">
							<table width="100%" border="0">
								<tbody>									
									<tr >
										<td width="16%" align=right>Patient ID<span class="mandatory">*</span></td>
										<td width="30%">
											<input type="text" 	class="input_field_medium validate[required,custom[onlyLetterNumber]]" id="patientId" maxlength="14" size="20" name="patientId" value="<%=patId%>" />
											<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/>
										</td>
										<td width="11%">
											<input 	name="fetch" type="submit" 	value="Search" id="fetch" class="addPointerEvents" onclick="set('ipAuthorizeSearch');mandatory();" />
										</td>
										<td></td>
										
										<td width="12%" align=right>Episode ID</td>
										<td width="22%">
											<input type="text" 	class="input_field_medium" id="episodeId" readonly="readonly" size="20" 	name="episodeId" value="<%=epdId%>"/>
										</td>
									</tr>
									<tr>
										<td align=right>Patient Name</td>
										<td >
											<input type="text" class="input_field_medium" id="patientName" readonly="readonly" size="20" name="patientName" value="<%=fName%> <%=mName%> <%=lName%>"/>
										</td>
										<td align=right>Age</td>
										<td>
											<input 	type="text" class="input_field_medium" id="age" readonly="readonly" size="15" name="age" value="<%=age%>"/>
											<input type="hidden" id="dateofBirth" name="dateofBirth"/>
										</td>
										<td align=right>Gender</td>
										<td>
											<input type="text" class="input_field_medium" id="gender" readonly="readonly" size="20" name="gender" value="<%=gender%>"/>
										</td>
									</tr>
									<tr >
										<td align=right>Consulting Dr.</td>
										<td width="18%">
											<input type="text" class="input_field_medium" id="consultingDr" readonly="readonly" size="20" name="consultingDr" value="<%=name%>"/>
										</td>
										<td align=right>Ref. Doctor	</td>
										<td >
											<input type="text" class="input_field_medium" id="refDoctor" readonly="readonly" size="15" name="refDoctor" value="<%=refDoc%>"/>
										</td>
										<td align=right >Ref. Hospital</td>
										<td>
											<input type="text" class="input_field_medium" id="refHospital" readonly="readonly" size="20" name="refHospital" value="<%=refHos%>"/>
										</td>
									</tr>
									<tr >
										<td width="16%" height="27" align=right>Payer-Plan</td>
										<%	int g=0;
											for(PaymentDetailsTbl form:forms){
												Hashtable ht =	util.getTPAListpayer(form.getPatientDetailsTbl().getPatientId(),form.getEpisodeDetailsTbl().getEpisodeId());
												ArrayList listOfIds = (ArrayList) ht.get("Ids");
												String id = "";
												String desc = "";
												
												if (listOfIds != null) {
												g = listOfIds.size();	%>
												<td>
											<%		for (int i = 0; i < listOfIds.size(); i++) {
														id = listOfIds.get(i).toString();
														desc = ht.get(id).toString();
														if(i==0){%>
															<%=desc%>	
											<%			}else{%>
															,<%=desc%>
											<%			}
													}%>
													</td> 
											<%	}
											}%>
									</tr>
									<tr >
										<td align=right colspan="3">Total Authorized Amount</td>
										<td colspan="4" align=left>
											<input type="text" class="input_field_medium" id="authAmt" readonly="readonly"  name="authAmt" 	value="<%=df.format(authAmt)%>"/>
										</td>
									</tr>
									<tr >
										<td align=right colspan="3">Post Bill Discount</td>
										<td colspan="4" align=left>
											<input type="text" class="input_field_medium" id="postBillDiscAmt" readonly="readonly"  name="postBillDiscAmt" 	value="<%=df.format(postBillDiscAmt)%>" />
										</td>
									</tr>
									<tr >
										<td align=right colspan="3">Paid Amount</td>
										<td colspan="4" align=left>
											<input type="text" class="input_field_medium" id="paidAmt" readonly="readonly"  name="paidAmt" 	value="<%=df.format(paidAmt)%>" />
										</td>
									</tr>
									<tr >
										<td align=right colspan="3">Due Amount</td>
										<td colspan="4" align=left>
											<input type="text" class="input_field_medium validate[required,custom[amount]]" id="dueAmount"  readonly="readonly"  name="dueAmount"  value="<%=df.format(due)%>"/>
										</td>
									</tr>
									<tr >
										<td align=right colspan="3">Paying Amount<span class="mandatory">*</span></td>
										<td colspan="4" align=left>
											<input type="text" class="input_field_medium validate[required,custom[amount]]" id="payingAmount"  name="payingAmount"  onblur="outs()" />
										</td>
									</tr>
									<tr>
										<td colspan="6">
											<table width="100%" border="0" id="paymentTbl">
												<tr align="center">
													<td colspan="11" align="left"><fieldset class="step"><legend>Payment Details</legend></fieldset></td>
												</tr>
												<tr class="hder">
													<td width="12%">Payment Mode<span class="mandatory">*</span></td>
													<td width="5%">Amount<span class="mandatory">*</span></td>
													<td width="12%">Card Holder Name<span class="mandatory">*</span></td>
													<td width="12%">Card Number<span class="mandatory">*</span></td>
													<td width="12%">Bank<span class="mandatory">*</span></td>
													<td width="12%">Card Type</td>
													<td width="8%">Batch Number</td>
													<td width="8%">Approval No.</td>
													<td width="6%" >Date<span class="mandatory">*</span></td>
													<td width="7%">Cheque/NEFT R.No<span class="mandatory">*</span></td>
													<td width="6%"class="amd">Remarks</td>
													<td width="6%">Delete</td>
												</tr>
												<tr>
													<td align="center">
														<select name="paymentMode2" id="paymentMode2" onChange="paymentModeSelectInitial();changeMandatory(this.value);" class="input_field_mdropdown validate[required]">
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
																<%}else{%>
																
																	<option value="<%=id%>" > <%=desc%></option>
																<%}
															 }	
														}catch(Exception ex){
															ex.printStackTrace();
														} %>	
														</select>
														<script>
												 $("#paymentMode2 option[value=1007]").hide();
														</script>
														
													</td>
													<td align="center"><input type="text" maxlength="10" name="amt2" id="amt2" class="input_field_small validate[required,custom[amount]" value="<%=df.format(due)%>" style="display:table"/></td>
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
													<td align="center"><select id="cardType2" name="cardType2" class="input_field_mdropdown validate[optional]" style="display:none">
															<option value="" >Select</option>
															<option value="VISA" >VISA</option>
															<option value="GoldCard" >Gold Card</option>
															<option value="Mastercard" >Master card</option>
														</select>
													</td>
													<td align="center"><input type="text" name="batchNo2" id="batchNo2" class="input_field_medium validate[optional]" style="display:none"/></td>
													<td align="center"><input type="text" name="approvalNo2" id="approvalNo2" class="input_field_medium validate[optional]" style="display:none"/></td>
													<td align="center"><input type="text" name="chequeDate" id="chequeDate"  placeholder="DD/MM/YYYY" size="7"  class="input_field_mdropdown validate[required, text-input datepicker]" readOnly style="display:none"> </td>										
													<td align="center"><input type="text" name="chequeNeftRno" id="chequeNeftRno"  type="String" class="input_field_mdropdown validate[required]" style="display:none"/></td>
													<td align="center"><input type="text" name="remarks" id="remarks"  style="display:none"/></td>
													<td align="center"></td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="PaymentModeAddButtonId" style="display:table;">
										<td colspan="4" align="right">
											<input type="button" id="btnAdd" value="Add Row" onClick="addPaymentModeRows()">
										</td>
									</tr>										
									<TR>
										<TH class=tblFooters align=right colSpan=7>
											<!-- <input type="submit" id="save1" name="save1" value="Save1" onclick="return checkBalance();"> -->
											<%if(request.getAttribute("patRecIdList")!=null){%>
												<input type="button" id="print" name="print" value="WithoutLogoPrint" onclick="WithoutLogoPrint()">
											<% } else { %>
												<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('ipAuthorizedAmountPay');return checkBalance();">
												<input type="submit" id="reset" name="reset" onclick="set('resetbill');return removeValidation();" value="Reset"/>
											<%} %>
											<input type="hidden" id="dispatch" name="dispatch">
											<input type="hidden" id="authorizeHeaderId" name="authorizeHeaderId" value="<%=authorizeHeaderId%>" />
											<input type="hidden" id="paymentTblLength" name="paymentTblLength" value="2">
											<input type="hidden" id="episodeType"  name="episodeType" 	value="<%=episodeType%>" />
											<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
										</TH>
									</TR>
								</tbody>
							</table>
						</td>
					</tr>		
				</table>			
			</form>
		</div>
	</div>
</body>