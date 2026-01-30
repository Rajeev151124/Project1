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
	<style>
			.pointerEvents{
			pointer-events:none !important;
			}.ui-widget-overlay {
                background:unset !important;
               }.ui-dialog{
				top: 587px;
				left: 1344px;
				height: auto;
				width: 183px !important;
				display: block;
				}
	</style>
	<script>
		//<![CDATA[ 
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

		function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
			if(target == 'search'){
				document.outpatient.dispatch.value=target; 
			 }else {
				//alert("else");
				 document.getElementById("save").style.pointerEvents = "none";        
				 setTimeout(function () {
				 document.getElementById("save").style.pointerEvents = "unset";
			  }, 3000); 
			  document.outpatient.dispatch.value=target; 
			 
		  
		     }
		}	
	function changeMandotory(value){
				
			if(value==1002 || value==1006){	
			
				$('#remarks2').toggleClass("validate[optional]");
			}else{
				$('#remarks2').addClass("validate[optional]");
			}
			/* if(value==1001 || value==1002 || value==1003  || value==1004 || value==1005){
				$('#tid2').removeClass("validate[required, custom[onlyNumbers,minSize[10],maxSize[10]]]");
				
			}else{
				$('#tid2').addClass("validate[required, custom[onlyNumbers,minSize[10],maxSize[10]]]");
			} */
			if(value==1004 || value==1005){
				//alert(value);
				$('#amt2').addClass("validate[required,custom[amount]]");
				$('#holderName2').addClass("validate[optional,custom[onlyLetterSp]]");
				$('#cardNumber2').addClass("validate[optional, custom[onlyNumbers,maxSize[16]]]");
				$('#bank2').addClass("validate[optional]");
				$('#cardType2').addClass("validate[optional]");
				$('#batchNo2').addClass("validate[optional]");
				$('#approvalNo2').addClass("validate[optional]");
				$('#chequeDate2').addClass("validate[optional,text-input datepicker]");
				$('#chequeNeftRno2').addClass("validate[required,maxSize[9]]");
				$('#tid2').removeClass("validate[optional, custom[onlyNumbers,minSize[3],maxSize[10]]]");
			}
			else if(value==1002 || value==1003 ){
				//alert("rk");
				//alert(value);
				//$('#amt').show();
				$('#amt2').addClass("validate[required,custom[amount]]");
				$('#holderName2').addClass("validate[required]");
				$('#cardNumber2').addClass("validate[required, custom[onlyNumbers,maxSize[16]]]");
				$('#bank2').addClass("validate[required]");
				$('#cardType2').addClass("validate[optional]");
				$('#batchNo2').addClass("validate[optional]");
				$('#approvalNo2').addClass("validate[optional],custom[onlyNumbers,minSize[1],maxSize[10]]]");
				$('#chequeDate2').addClass("validate[required, text-input datepicker]");
				$('#chequeNeftRno2').addClass("validate[optional]");
				$('#remove').addClass("validate[optional]");
				$('#tid2').addClass("validate[optional, custom[onlyNumbers,minSize[3],maxSize[5]]]");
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
			
		}
		function applyPrivilegeCardDiscount(){
			if(document.getElementById('isPrivilegeDisc').value==0){
				$('<div></div>').appendTo('body').html('<div><h5>Patient is elgible for Discount.!! </br> Do you want to allow??</h5></div>').dialog({
					modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
					width: 'auto', resizable: false,
					buttons: {
						No: function () {
							$(this).dialog("close");
							window.close();
						},
						Yes: function () {
							$(this).dialog("close");
							calculateDiscAmt();
						}
					},
					close: function (event, ui) {
						$(this).remove();
						window.close();
					}
				});
			}else{
				jQuery.blockUI({ 
					theme:     true, 
					title:    'PAYMENT', 
					message:  'Privilege card discount applied already..!!', 
					timeout:   2000 
				});
			}
		}
		function calculateDiscAmt(){
			var length = document.getElementById('materialIdsTblLength').value;
			var privilegeCardDiscAmt = 0;
			for(var i=1;i<=length;i++){
				if(document.getElementById('materialServiceId'+i).value=="DROP000021"){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'PAYMENT', 
						message:  'Privilege card discount is not applicable on Consultation.', 
						timeout:   2000 
					});
				}else if(document.getElementById('billHeadsId'+i).value=="8"){//Only on Investigations
					var servicePrice = document.getElementById('servicePrice'+i).value;
					var percentageinRs=(servicePrice)*(10 /100);//10% discount
					var discAmt = percentageinRs.toFixed(0);
					privilegeCardDiscAmt = parseFloat(privilegeCardDiscAmt)+parseFloat(discAmt);
				}else{
					
				}
			}
			if(privilegeCardDiscAmt>0){
				var totalAmount = document.getElementById('amount').value;
				document.getElementById('lessDiscount').value = privilegeCardDiscAmt;
				var netAmt = parseFloat(totalAmount)-parseFloat(privilegeCardDiscAmt);
				document.getElementById('totalBillAmount').value = Number(netAmt).toFixed(2);
				document.getElementById('dueAmount').value = netAmt.toFixed(2);
				document.getElementById('payingAmount').value = netAmt.toFixed(2);
				document.getElementById('amt2').value = netAmt.toFixed(2);
				document.getElementById('isPrivilegeDisc').value=1;
			}
			
		}
	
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
			if (request.getParameter("patient") != null) {
				String paId = (String) request.getAttribute("patient");%>
				document.getElementById("patientId").value='<%=paId%>';
	<%		}
			int j = 1;
			String patid ="";
			String s[] = new String[2];
			if(request.getParameter("patid")!=null){
				patid = request.getParameter("patid");
				s=patid.split("=");
				patid = s[1];
			}
			String patFullName="";
			//String lName="";
			//String mName="";
			String dob="";
			String gender="";
			String name="";
			Long consultingDrId=0l;
			String refDoc="";
			String refHos="";
			String discId="";
			String age="";
			Double outStandingAmt	=	0.0;
			if (request.getAttribute("FormBean") != null) {
				form = (PaymentDetailsTbl) request.getAttribute("FormBean");
				if(form.getPatientDetailsTbl()!=null){
					patFullName = util.getPatientFullName(form.getPatientDetailsTbl());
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
						consultingDrId = form.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId();
						name=form.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+form.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
					}
					if(form.getEpisodeDetailsTbl().getRefDoctor()!=null){
						if(form.getEpisodeDetailsTbl().getMasterReferralSourceTbl()!=null ){
							refDoc=form.getEpisodeDetailsTbl().getRefDoctor();
						}
						
					}
					if(form.getEpisodeDetailsTbl().getRefHospital()!=null&&!form.getEpisodeDetailsTbl().getRefHospital().equals("")){
						refDoc=form.getEpisodeDetailsTbl().getRefHospital();
					}
				}
				//System.out.println("print------"+form.getRenderedList());
				String renderedText="";
				if(form.getRenderedList()!=null && form.getRenderedList().size()>0){
					for(Integer val:form.getRenderedList()){
						if(renderedText.equalsIgnoreCase("")){
							renderedText=val.toString();
						}else{
							renderedText=renderedText+"@"+val.toString();
						}
					}%>
					document.getElementById('renderedText').value='<%=renderedText%>';
	<%			}
				if(form.getTotalAuthAmount()!=null){
					outStandingAmt	=	form.getTotalAuthAmount();
				}
				if(form.getDiscountHeaderTbl()!=null){
					discId=form.getDiscountHeaderTbl().getDiscountId();
				}%>
				$('#patientId').attr('readonly', true);
				//document.getElementById('paymentMode2').value = 1001;
				paymentModeSelectInitial();changeMandotory(1001);
		<%	}%>
	//	document.getElementById("paymentMode2").options[7].disabled = true;
	}		
		
		$(document).ready(function(){
		<%
			if(request.getAttribute("epdPatId")!=null && !request.getAttribute("epdPatId").equals("") && request.getAttribute("epdid")!=null &&  !request.getAttribute("epdid").equals("")){%> 
			<%String patId=(String)request.getAttribute("epdPatId");
				String epId=(String)request.getAttribute("epdid");
				%>
			document.getElementById('patientId').value='<%=patId%>';
			document.getElementById('episodeId').value='<%=epId%>';
			      document.outpatient.dispatch.value	=	'search';
				  $('#outpatient').trigger('submit'); 
			    
			<% }%>
		//	 $("#paymentMode2 option[value='1006']").hide();
		
		//added code for patientContribution
		<% 
		    Double patientCont = 0.00;
			/* int first= 0;
		     if(request.getAttribute("list")!=null && !request.getAttribute("list").equals("")){
				  ArrayList conList = (ArrayList)request.getAttribute("list");
				  Iterator itr = conList.iterator();
				  first++;
					while(itr.hasNext()){
					  if(first==1){
						PaymentDetailsTbl patD	= (PaymentDetailsTbl)itr.next();
						System.out.println("patient contributon======" + patD.getTotalPatientContribution());
						patientCont = patD.getTotalPatientContribution();
					  }
					}
			 } */
		     
		   //  Double patContAmount = 0.00;
				if(request.getAttribute("patientAmount")!= null){
					patientCont = (Double)request.getAttribute("patientAmount");
				}
		%>
		//code for appStatus
		<% 
	  	String appStatus="";
	   if(request.getAttribute("appStatus")!= null && !request.getAttribute("appStatus").equals("")){
		   appStatus = request.getAttribute("appStatus").toString();
		   //System.out.println("appStatus=================="+ appStatus);
		}
		if(request.getAttribute("privilegeCardDiscount")!= null && !request.getAttribute("privilegeCardDiscount").equals("")){%>
			$('#privilegeCardDiscount').show();
			//$('#discount1').hide();
	<%	} %>
		
         //added code for patientType
		<%
			String patientType="";
			if(request.getAttribute("patientType")!=null && !request.getAttribute("patientType").equals("")){
				patientType= request.getAttribute("patientType").toString();
			 	//System.out.println("=======patientType========="+patientType); %>
			 	document.getElementById('patientType').value='<%=patientType%>';
		<%	}else{
			patientType = null;
			}
		%>
		//end of the code for patientType
		//code for totalPatientContribution
		// <% 
			//Double patientCont = 0.00;
				//if(request.getAttribute("totalPatientContribution")!=null && !request.getAttribute("totalPatientContribution").equals("")){
					//patientCont = (Double)request.getAttribute("totalPatientContribution");
					//System.out.println("=======patientCont========="+patientCont);
				//}else{
					//patientCont = 0.00;
				//} %>
		//end of the code for patientContribution	
			
		<%	if(request.getAttribute("patientId")!=null && request.getAttribute("episodeId")!=null){
				//System.out.println("...........///////////");
				%>
				<%String patId=(String)request.getAttribute("patientId");
				String epId=(String)request.getAttribute("episodeId");
				//System.out.println("/////..."+patId+".."+epId);
				%>       
				document.getElementById("patientId").value		=	'<%=patId%>';
				document.getElementById("episodeId").value		=	'<%=epId%>';
				document.outpatient.dispatch.value	=	'search';
				//$('#paymentMode').removeClass('validate[required]');
				$('#paymentType').removeClass('validate[required]');
				$('#payingAmount').removeClass('validate[required]');
				
				$('#outpatient').trigger('submit'); 

		<%	}if((request.getAttribute("name")!=null && !request.getAttribute("name").equals("")) && (request.getAttribute("AuthorizePrint")!=null && !request.getAttribute("AuthorizePrint").equals("")) ){
			String Name	=	request.getAttribute("name").toString();
			String recId	=	request.getAttribute("AuthorizePrint").toString();%>
			$('#authPrint').show();
		  $('#authPrintLogo').show();
			//printFile1('<%=Name%>');
			
			window.open("Prints/"+"<%=recId%>"+".pdf","","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			window.focus();
			window.open("Prints/Payment"+"<%=Name%>"+".pdf","","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			window.focus();
			
	<%	}if(request.getAttribute("AuthorizePrint")!=null && !request.getAttribute("AuthorizePrint").equals("")){
				String recId	=	request.getAttribute("AuthorizePrint").toString();%>
				$('#authPrint').show();
				$('#authPrintLogo').show();
				printFile('<%=recId%>');
				
		<%	} %>
			
			$("#outpatient").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
			
			/* var a = Integer.parseInt(document.getElementById("amount"));
			var b = Integer.parseInt(document.getElementById("lessDiscount"));
			var c = a-b;
			document.getElementById("totalBillAmount").value=c; */
		});
		
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchOpenEpisodeNotInRtdForPayment", //  changed for IP adn OP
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
					$(" #patientStatus ").val(ui.item.patientStatus);
					
					if(ui.item.patientStatus=='Inactive'){
						$('#blockedId').html("<marquee width='100%' id='marque'></marquee>");
							document.getElementById("marque").textContent = "This Patient is Inactive... Remarks:"+ui.item.remarks;
					}
					
					$(" #category ").val(ui.item.category);
					if(ui.item.category=='Foreign National'){
						alert("Only dollars are accepted");
					}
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
				.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+ "-" +item.episode+ "-" +item.openDate+"-" +item.category+ "</a>" )
				.appendTo( ul );
				
			};	
			
		});
		
		function printFile(receiptId){
			 window.open("Prints/"+receiptId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			 window.focus();
		}/* function printFile1(Name){
			 window.open("Prints/"+Name+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			 window.focus();
		} */
			
		function certify(){
			<%if(request.getAttribute("AuthorizePrint")!=null && !request.getAttribute("AuthorizePrint").equals("")){
				String recId	=	request.getAttribute("AuthorizePrint").toString();%>
				printFile('<%=recId%>');
			<%}%>
		}
		function withoutLogoPrint(){
			<%if(request.getAttribute("AuthorizePrint")!=null && !request.getAttribute("AuthorizePrint").equals("")){
				String recId	=	request.getAttribute("AuthorizePrint").toString();%>
				printWithoutFile('<%=recId%>');
			<%}%>
		}
		function printWithoutFile(receiptId){
			 window.open("Prints/"+receiptId+"WithoutLogo.pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			 window.focus();
		}
		function validation() {  
			var pid=document.getElementById("patientId").value; 
			var pmode=document.getElementById("paymentType").value; 
			if(pid=="") { 
				alert("Please enter patientId"); 
				document.getElementById("patientId").focus(); 
				return false;
			}
			else if(pmode=="") {
				alert("Select payment mode"); 
				document.getElementById("paymentType").focus(); return false; 
			} else if(document.getElementById("payingAmount").value=="") { 
				alert("Please enter pay Amount"); 
				document.getElementById("payingAmount").focus(); 
				return false; 
			}
		return true; 
		}
		function removeValidation(){
			$("#outpatient")[0].submit();
		}		
		function mandatory(){
			$("#paymentType").removeClass("validate[required]");
			$("#payingAmount").removeClass("validate[required,custom[amount]]");
		}	
		function resetServiceValue(){
			$('#blockedId').html(" ");
			document.getElementById("patientId").value='';
			document.getElementById("patientId").readOnly=false;
			document.getElementById("episodeId").value='';
			document.getElementById("episodeId").readOnly=false;																																																																																																																																																																																																																																																																																																																																																																						
		}


		function subAmount(i){
			var groupAmount		=	parseFloat(document.getElementById("totalAmount"+i).value);
			var BillAmount		=	parseFloat(document.getElementById("dueAmount").value);
			var pay				= 	parseFloat(document.getElementById("payingAmount").value);
			//var discount		= 	parseFloat(document.getElementById("lessDiscount").value);
			var discount		= 	parseFloat(document.getElementById("discountAmtGrp"+i).value);
			var temp;
			if(document.getElementById("authorize"+i).checked){
				temp	=	parseFloat((pay-groupAmount)+discount);
				document.getElementById("payingAmount").value	=	temp;
			}else{
				temp	=	parseFloat((pay+groupAmount)-discount);
				document.getElementById("payingAmount").value	=	temp;
			}
			var length = document.getElementById("length").value;
			document.getElementById("amt2").value	=	parseFloat(document.getElementById("payingAmount").value);
			
			//disable payment type  and payment mode when all group items are authorized
			var flag1	=	true;
			for(var j=1;j<=length;j++){
				if(!(document.getElementById("authorize"+j).checked)){
					flag1= false;
				}
			}
			if(flag1){
				//document.getElementById("paymentType").style.display="none";
				document.getElementById("paymentTbl").style.display="none";
				document.getElementById("PaymentModeAddButtonId").style.display="none";
				//document.getElementById("typedisplayId").style.display="none";
				document.getElementById("transType").style.display="none";
			}else{			
				//document.getElementById("paymentType").style.display="table";
				document.getElementById("paymentTbl").style.display="table";
				document.getElementById("PaymentModeAddButtonId").style.display="table";
				//document.getElementById("typedisplayId").style.display="table";
				document.getElementById("transType").style.display="table-row";
			}
			checkRemarkField(i);
			
		}
		
		function checkRemarkField(iteration){
			var serLength	=	document.getElementById("length").value;
			for(var i=1;i <= serLength;i++){
				if(document.getElementById("authorize"+i).checked){
					$('#remark'+i).addClass('validate[required]');
				}else{
					$('#remark'+i).removeClass('validate[required]');
				}
			}
		}
		
		function selectPayer(value){
			
			if(value	==	"OPCR"){
				//document.getElementById("groupId").style.display="none";
				document.getElementById("paymentTbl").style.display="none";
				document.getElementById("PaymentModeAddButtonId").style.display="none";
				document.getElementById("depositRow").style.display="none";
				//alert();
				//var serLength	=	document.getElementById("length").value;
				//for(var i=1;i <= serLength;i++){
				//	document.getElementById("authorize"+i).checked	=	false;
				//}
			}else if(value == "DPST"){
				var id = "";
				document.getElementById("depositRow").style.display="table-row";
				var jqxhr = $.post("ajaxAction.do?dispatch=getDepositAmount&patientId="+document.getElementById("patientId").value, {type: "data", success: function (data){} })
					.done(function(responseText) { 
						if(responseText!= null && responseText !="") {
							var columns = responseText.split(",");
							id=columns[0];
							document.getElementById("depositAmt").value = columns[1];
						}
					})
				   $('[name=paymentMode2]').val(1007);	
					
			}else{
				if(document.getElementById('patientType').value!='CREDIT'){
					document.getElementById("groupId").style.display="table";
				}
				document.getElementById("paymentTbl").style.display="table";
				document.getElementById("PaymentModeAddButtonId").style.display="table";
				document.getElementById("depositRow").style.display="none";
			}
		}
		
		function getAmountFromDeposit(value){
			var tbl = document.getElementById('paymentTbl');
			var lastRow = tbl.rows.length;
		for(var i=2;i<=lastRow-1;i++){
            if(!(document.getElementById("fromDepositAmount").checked)){
			document.getElementById("depositRow").style.display="none";
			$('#paymentMode'+i).val(1001)
			        //Added by srikar for deposite conditions
			        document.getElementById("paymentMode"+i).options[1].disabled = false;
					document.getElementById("paymentMode"+i).options[2].disabled = false;
					document.getElementById("paymentMode"+i).options[3].disabled = false;
					document.getElementById("paymentMode"+i).options[4].disabled = false;
					document.getElementById("paymentMode"+i).options[5].disabled = false;
					document.getElementById("paymentMode"+i).options[6].disabled = false;
					document.getElementById("paymentMode"+i).options[7].disabled = true;
					document.getElementById("paymentMode"+i).options[8].disabled = false;
					//document.getElementById("PaymentModeAddButtonId").style.display="table";//
					//End here
			}else if(value=="DPST"){
				var id = "";
				document.getElementById("depositRow").style.display="table-row";
				var jqxhr = $.post("ajaxAction.do?dispatch=getDepositAmount&patientId="+document.getElementById("patientId").value, {type: "data", success: function (data){} })
					.done(function(responseText) {
					i=i-1;
					if(responseText!= null && responseText !="") {							
							var columns = responseText.split(",");
							id=columns[0];
							document.getElementById("depositAmt").value = columns[1];  
							//$('[name=paymentMode2]').val(1007);
							$('#paymentMode'+i).val(1007)
							//Added by srikar for deposite conditions
							//alert("===i==="+i);
				             document.getElementById("paymentMode"+i).options[1].disabled = true;
				             document.getElementById("paymentMode"+i).options[2].disabled = true;
					         document.getElementById("paymentMode"+i).options[3].disabled = true;
					         document.getElementById("paymentMode"+i).options[4].disabled = true;
					         document.getElementById("paymentMode"+i).options[5].disabled = true;
							 document.getElementById("paymentMode"+i).options[6].disabled = true;
							 document.getElementById("paymentMode"+i).options[7].disabled = false;
							 document.getElementById("paymentMode"+i).options[8].disabled = true;
					        // document.getElementById("PaymentModeAddButtonId").style.display="none";
							//End here
                          //amountadj(document.getElementById("depositAmt").value);
						} else{
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Pyament', 
								message:  'No Deposit Amount for this patient ', 
								timeout:   2000 
							});
							 document.getElementById("fromDepositAmount").checked= 	false;
                           }
						});
				}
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
					//alert("sds");	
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
		function checkball(){
			
				var due		=	parseFloat(document.getElementById("dueAmount").value);
				var pay		=	parseFloat(document.getElementById("payingAmount").value);
				if(pay>due){
					return true;
				}else{
					//alert("sds");	
					 jQuery.blockUI({ 
							theme:     true, 
							title:    'Payment', 
							message:  'Paying amount is greater than amount due', 
							timeout:   2000 
						});
					return false;
				}
				//alert();
		}
		function addPaymentModeRows(){
			var mlastRow=document.getElementById('paymentTbl').rows.length-1;
			var tbl = document.getElementById('paymentTbl');
			var lastRow = tbl.rows.length;
			// if there's no header row in the table, then iteration = lastRow + 1
			if(lastRow < 20){
			//if(lastRow < 7){
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);//alert(iteration);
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
								if("<%=id%>"!=1007){
									if("<%=id%>"==1001){
										objOption1.selected = true
									}
									el0.options.add(objOption1)
								}
		<% 				}
					} catch(Exception ex) {
						ex.printStackTrace();
					} 	%>
				el0.onchange	=	function (){paymentModeSelect(this.value,iteration);};				
				cell10.appendChild(el0);
				/* if(document.getElementById("totalBillAmount").value>=200000){
					$("#paymentMode"+iteration+" "+"option[value='"+1001+"']").attr("disabled","disabled");
				} */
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
				el5.className	=	'input_field_mdropdown validate[optional]';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el5.style.display='none';
				el5.options.add(objOption)
				var objOption1	=	document.createElement('option');
				var objOption2	=	document.createElement('option');
				var objOption3	=	document.createElement('option');
				var objOption4	=	document.createElement('option');
				var objOption5	=	document.createElement('option');
				var objOption6	=	document.createElement('option');
				objOption1.text	=	"VISA Card"; 
				objOption1.value=	"VISA";
				objOption2.text	=	"VISA ELECTRON"; 
				objOption2.value=	"VISAELECTRON";
				objOption3.text	=	"MASTER CARD"; 
				objOption3.value=	"MASTERCARD";
				objOption4.text	=	"MAESTRO"; 
				objOption4.value=	"MAESTRO";
				objOption5.text	=	"CIRRUS"; 
				objOption5.value=	"CIRRUS";
				objOption6.text	=	"AMERICAN EXPRESS"; 
				objOption6.value=	"AMERICANEXPRESS";
				el5.options.add(objOption1);
				el5.options.add(objOption2)
				el5.options.add(objOption3)	
				el5.options.add(objOption4)
				el5.options.add(objOption5)
				el5.options.add(objOption6)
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

				var cell71 = row.insertCell(8);
				var el71 = document.createElement('input');
				el71.type = 'text';
				el71.name = 'tid' + iteration;
				el71.id = 'tid' + iteration;
				el71.className	=	"input_field_medium validate[optional,custom[onlyNumbers,minSize[3]]]"; 
				el71.style.display='none';
				cell71.align	=	'center'
				cell71.appendChild(el71);
				
				//added code for date
				var cell8= row.insertCell(9);
				var el8=document.createElement("input");
				el8.type='text';
				el8.name='chequeDate'+ iteration;
				el8.id='chequeDate'+ iteration;
				el8.className="input_field_medium validate[required, text-input datepicker]";
				el8.style.display='none';
				cell8.align='center';
				cell8.appendChild(el8);
				
				//added code for cheque/neft R.no
				var cell9= row.insertCell(10);
				var el9=document.createElement("input");
				el9.type='text';
				el9.name='chequeNeftRno'+ iteration;
				el9.id='chequeNeftRno'+ iteration;
				el9.className="input_field_medium validate[required]";
				el9.style.display='none';
				cell9.align='center';
				cell9.appendChild(el9);
												
				//added code for remarks
				var cell10= row.insertCell(11);
				var el10=document.createElement("input");
				el10.type='text';
				el10.name='remarks'+ iteration;
				el10.id='remarks'+ iteration;
				el10.className="input_field_medium validate[optional]";
				el10.style.display='none';
				cell10.align='center';
				cell10.appendChild(el10);
									
				//create a cell for delete --7
				var cell11 = row.insertCell(12);
				var el11 = document.createElement('img');
				el11.name = 'rowDel' + iteration;
				el11.id = 'rowDel' + iteration;
				el11.src="images/delete.png";
				el11.onclick = function(){deleteRecordFromServicesTable(iteration)};
				cell11.appendChild(el11);
				dynamicCal(iteration);
					document.getElementById("paymentTblLength").value	=	lastRow;
					//alert(""+document.getElementById("paymentTblLength").value);
			}else{
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Pyament Mode', 
					message:  'Can Not Allow More Than 3 Rows ', 
					timeout:   2000 
				});
			}	
		}
		
		//Delete from Services Table
	function deleteRecordFromServicesTable(index) {

		document.getElementById('rowDel' + index).onclick	=	"";
		$('<div></div>').appendTo('body')
			.html('<div><h6><br> Do you want to Delete?</h6></div>')
			.dialog({
				modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
				width: '150px', resizable: false,position:"top",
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
								 $("#chequeDate" + i).datepicker("destroy");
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
								$("#chequeDate" + j).datepicker({ minDate: 0 });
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
			
		function paymentModeSelect(value,iteration){
			//alert("paymentModeSelect");
			if(document.getElementById("paymentMode"+iteration).value=='1001'){
				document.getElementById("amt"+iteration).style.display="table";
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
			}else if(document.getElementById("paymentMode"+iteration).value=='1002' || document.getElementById("paymentMode"+iteration).value=='1003'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="table";
				document.getElementById("cardNumber"+iteration).style.display="table";
				document.getElementById("bank"+iteration).style.display="table";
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
				
			}else if(document.getElementById("paymentMode"+iteration).value=='1007'){
				document.getElementById("amt"+iteration).style.display="table";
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
				
			}else if(document.getElementById("paymentMode"+iteration).value=='1006'){
				document.getElementById("amt"+iteration).style.display="table";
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
			
			else if(document.getElementById("paymentMode"+iteration).value=='1008'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="table"; 
				document.getElementById("rowDel"+iteration).style.display="table";
			}
			
			else if(document.getElementById("paymentMode"+iteration).value=='1009'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="table";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="table"; 
				document.getElementById("rowDel"+iteration).style.display="table";
			}
			
			
			else{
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
		
	function paymentModeSelectInitial(){
		
		//alert("paymentModeSelectInitial**********");
		//alert('payment mode:'+document.getElementById("paymentMode2").value);
		if(document.getElementById("paymentMode2").value=='1001'){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="none";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}else if(document.getElementById("paymentMode2").value=='1002' || document.getElementById("paymentMode2").value=='1003'){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="table";
			document.getElementById("cardNumber2").style.display="table";
			document.getElementById("bank2").style.display="table";
			document.getElementById("cardType2").style.display="table";
			document.getElementById("batchNo2").style.display="table";
			document.getElementById("approvalNo2").style.display="table";
			document.getElementById("tid2").style.display="table";
			document.getElementById("chequeDate2").style.display="table";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}else if(document.getElementById("paymentMode2").value=='1004' || document.getElementById("paymentMode2").value=='1005'){
			//alert('cheque');
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="table";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="table";
			document.getElementById("chequeNeftRno2").style.display="table";
			document.getElementById("remarks2").style.display="table";
		}else if(document.getElementById("paymentMode2").value=='1006' ){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="table";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="table";
			document.getElementById("chequeDate2").style.display="table";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="none";
		}
		else if(document.getElementById("paymentMode2").value=='1008' ){
		//	alert("f");
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="table";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}
		
		else if(document.getElementById("paymentMode2").value=='1009' ){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="table";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="table";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}
		
		
		else{
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="none";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}		
	}
		function checkBalance1(){
			var payingAmt	=	parseFloat(document.getElementById("payingAmount").value);
			var depositAmt	=	parseFloat(document.getElementById("depositAmt").value);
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
			}
			//for IPAR and IPRC
			if(((document.getElementById("paymentType").value=='IPAR') && (document.getElementById("fromDepositAmount").checked==true)) || ((document.getElementById("paymentType").value=='IPRC') && (document.getElementById("fromDepositAmount").checked==true))){
				if((payingAmt>depositAmt)){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Deposit', 
						message:  'Paying Amount Not More than Deposited Amount', 
						timeout:   2000 
					});
					document.getElementById("fromDepositAmount").checked = false;
                    if(document.getElementById("fromDepositAmount").checked == false){
                    $('[name=paymentMode2]').val(1001);
			        //Added by srikar for deposite conditions
			        document.getElementById("paymentMode2").options[1].disabled = false;
					document.getElementById("paymentMode2").options[2].disabled = false;
					document.getElementById("paymentMode2").options[3].disabled = false;
					document.getElementById("paymentMode2").options[4].disabled = false;
					document.getElementById("paymentMode2").options[5].disabled = false;
					document.getElementById("paymentMode2").options[6].disabled = false;
					document.getElementById("paymentMode2").options[7].disabled = true;
					document.getElementById("paymentMode2").options[8].disabled = false;//End here
                }
					document.getElementById("depositRow").style.display="none";
					$('[name=paymentMode2]').val(1001);
					return false;
				}
			}
		}
		
		function getConvetedVal(val){
			var refactorVal	=	val;
			var payingAmt	=	parseFloat(document.getElementById("payingAmount").value);
			if(payingAmt == ""){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'PAYMENT', 
					message:  'Please Enter Paying Amount', 
					timeout:   2000 
				});
				document.getElementById("convetedVal").value = "";
				return false;
			}else if(refactorVal == ""){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'PAYMENT', 
					message:  'Please Enter Refactor Value', 
					timeout:   2000 
				});
				document.getElementById("convetedVal").value = "";
				return false;
			}
			var fVal	=	payingAmt / parseFloat(refactorVal); //changed multiplication logic to division
			document.getElementById("convetedVal").value = fVal.toFixed(2);
		}
		
		
		function getEnableConversion(){
			if(document.getElementById('curConCheck').checked) {
				document.getElementById("currRowID").style.display='table-row';
				document.getElementById("refctrRowID").style.display='table-row';
				document.getElementById("convrtRowID").style.display='table-row';
			}else{
				document.getElementById("currRowID").style.display='none';
				document.getElementById("refctrRowID").style.display='none';
				document.getElementById("convrtRowID").style.display='none';
			}
		}
		
		function checkBalance(){
			var payingAmt	=	parseFloat(document.getElementById("payingAmount").value);
			var depositAmt	=	parseFloat(document.getElementById("depositAmt").value);
			var tbl 		= 	document.getElementById('paymentTbl');
			var lastRow 	= 	tbl.rows.length;
			var totalAmt	=	0.0;
			for(var i=2;i<lastRow;i++){
				if(document.getElementById("amt"+i).value != ""){
					totalAmt	=	totalAmt+parseFloat(document.getElementById("amt"+i).value);
				}
			}
			//alert(totalAmt+""+payingAmt)
			if(payingAmt != totalAmt && document.getElementById("paymentType").value!='OPCR'){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'PAYMENT', 
					message:  'Amount not match in payment mode', 
					timeout:   2000 
				});
				return false;
			}
			//alert("------paymentType------"+document.getElementById("paymentType").value);
			if(((document.getElementById("paymentType").value=='OPCS') && (document.getElementById("fromDepositAmount").checked==true))){
				if((payingAmt>depositAmt)){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Deposit', 
						message:  'Paying Amount Not More than Deposited Amount', 
						timeout:   2000 
					});
					document.getElementById("fromDepositAmount").checked = false;
					if(document.getElementById("fromDepositAmount").checked == false){
						$('[name=paymentMode2]').val(1001);
						//Added by srikar for deposite conditions
						document.getElementById("paymentMode2").options[1].disabled = false;
						document.getElementById("paymentMode2").options[2].disabled = false;
						document.getElementById("paymentMode2").options[3].disabled = false;
						document.getElementById("paymentMode2").options[4].disabled = false;
						document.getElementById("paymentMode2").options[5].disabled = false;
						document.getElementById("paymentMode2").options[6].disabled = false;
						document.getElementById("paymentMode2").options[7].disabled = true;
						document.getElementById("paymentMode2").options[8].disabled = false;//End here
					}
					document.getElementById("depositRow").style.display="none";
					$('[name=paymentMode2]').val(1001);
					return false;
				}
			}
			
			//Authenticate code
			var flag1	=	false;
			/*var length = document.getElementById("length").value;
			for(var j=1;j<=length;j++){
				if((document.getElementById("authorize"+j).checked)){
					flag1= true;
				}
			}*/
			if(document.getElementById("outamt").value>0){
				flag1= true;
			}
		   if(flag1){
			 
				if(document.getElementById("authenticatedBy").value==""){
					//alert("hie2"+flag1);
					
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Authenticate', 
						message:  'Please Enter Authenticate Credentials', 
						timeout:   2000 
					});
					return false;
				}
		    }else{
					return true;
			}
			
			
		}
/* 		
		function amountBalance(value,iteration){
			var payingAmt	=	parseFloat(document.getElementById("payingAmount").value);
			document.getElementById("amt2").value	=	payingAmt	-	document.getElementById("amt"+iteration).value
			//alert(value);
		} */
		function amountBalance(value,iteration){
			var tbl = document.getElementById('paymentTbl');
			var lastRow = tbl.rows.length;
			var amt=0.00;
			for(var i=3;i<lastRow;i++){
				if(document.getElementById("amt"+i).value !=''){
					amt	=	amt	+ parseFloat(document.getElementById("amt"+i).value);
				}	
			}
			var payingAmt	=	parseFloat(document.getElementById("payingAmount").value);
			var remain		=	payingAmt	-	amt;
			if(remain >0){
				document.getElementById("amt2").value	=	remain;
			}else{
				document.getElementById("amt2").value	=	0.00;
			}
			//alert(value);
		}

		function removeValidationForIP(value){
			//alert(value);
			var dueAmount =  document.getElementById("dueAmount").value;
			if(value=='IPAR'){
				//document.getElementById('payingAmount').readOnly=true;
				/* if(document.getElementById('fromDepositAmount').checked){
					document.getElementById("depositRow").style.display="none";
					$('[name=paymentMode2]').val(1001);
					document.getElementById("depositAmt").value = "";
					document.getElementById('fromDepositAmount').disabled = false;
				}
				document.getElementById('fromDepositAmount').disabled=true;
				document.getElementById("depositId").style.display="none"; */
				
				document.getElementById('payingAmount').readOnly=false;
				document.getElementById('fromDepositAmount').disabled=false;
				document.getElementById("depositId").style.display="none";
				
			}else{
				document.getElementById('payingAmount').value = dueAmount;
				document.getElementById('payingAmount').readOnly=true;
				document.getElementById('fromDepositAmount').disabled=false;
				document.getElementById("depositId").style.display="none";
			}
		}	
		
		function validationpaying(){
			var pay =  document.getElementById("payingAmount").value;
			var dues = document.getElementById("dueAmount").value; 
			
			if(parseInt(pay)>parseInt(dues)){
				jQuery.blockUI({ 
						theme:     true, 
						title:    'Payment', 
						message:  'Paying amount is greater than dueamount', 
						timeout:   2000 
					});
					document.getElementById("payingAmount").value = dues;
					document.getElementById("amt2").value = dues;
					document.getElementById("outamt").value = 0.0;
					return false;
			}else{				
				return true;
				document.getElementById("amt2").value	= pay;
			}
			
		}	
		function outs(out){
			var totbill =  parseFloat(document.getElementById("totalBillAmount").value);
			
			var pay =  document.getElementById("payingAmount").value;
			var dues = document.getElementById("dueAmount").value; 
			
			
			var authamount = dues - pay;
			document.getElementById("outamt").value = authamount.toFixed(2);
			
			var flag1	= false;
			if(pay== 0.0 ){
				flag1= true;
			}
			if(flag1){
				document.getElementById("paymentTbl").style.display="none";
				document.getElementById("PaymentModeAddButtonId").style.display="none";
				document.getElementById("transType").style.display="none";
			}else{			
				document.getElementById("paymentTbl").style.display="table";
				document.getElementById("PaymentModeAddButtonId").style.display="table";
				document.getElementById("transType").style.display="table-row";
			}

			document.getElementById("amt2").value = parseFloat(document.getElementById("payingAmount").value);
			
		}

        function makeArray0() {
				for (i = 0; i<makeArray0.arguments.length; i++)
				this[i] = makeArray0.arguments[i];
			}
        var numbers = new makeArray0('','One','Two','Three','Four','Five','Six','Seven','Eight','Nine','Ten','Eleven','Twelve','Thirteen','Fourteen','Fifthteen','Sixteen','Seventeen','Eighteen','Nineteen');
			    var numbers10 = new makeArray0('Zero','Ten','Twenty','Thirty','Fourty','Fifty','Sixty','Seventy','Eighty','Ninety');
        function checkAmount() {
				let input = document.getElementById("payingAmount").value;
				if(input === "0" || input === "0.00" || input === "0.000" || input === "0.0") {
        if (document.getElementById("wordId") != null) {
            document.getElementById("wordId").innerHTML = "Zero Rupees";
        } else {
            const el = document.createElement('div');
            el.id = "wordId";
            el.innerHTML = "Zero Rupees";
            const amntInWords = document.getElementById('amntInWords');
            amntInWords.appendChild(el);
        }
        return;
    }
				input = input.replace("-", "");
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
						((( lakhs > 0 || thousands > 0 || hundreds > 0 || rupees > 0 ||	paise > 0) && crores > 0) ? 'And ' : '') +
							(lakhs > 0 ? fN(lakhs) + ' Lakhs ' : '') +
							(thousands > 0 ? fN(thousands) + ' Thousand ' : '') +
							(hundreds > 0 ? fN(hundreds) + ' Hundred ' : '') +
							(rupees > 0 || hundreds >0 ? fN(rupees) + ' Rupees' : '') +
							((Math.floor(input) > 0 && paise > 0) ? '' : '') +
							(paise > 0 ? fN(paise) + ' paise' : '');
							var next=output.substring(3);
							var concat=next.substring(0,1).toUpperCase() + next.substring(1)
							var concat=next.substring(0,1) + next.substring(1)
							var inwords = output.substring(0,3) + concat;
					
					if(document.getElementById("wordId")!=null){
						document.getElementById("wordId").innerHTML="";
						document.getElementById("wordId").innerHTML = inwords;					
					}else{
						const el = document.createElement('div');
						el.id="wordId";
						el.innerHTML="";
						el.innerHTML = inwords;
						const amntInWords = document.getElementById('amntInWords');
						amntInWords.appendChild(el);
					}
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
			 function refreshCurrentPage(){
				// alert("restart");
				 location.reload();
			 }
			
			
	</script>
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Payment</h3>    
				</div>
			
			<div id="blockedId" style="background: rgb(96, 146, 195) none repeat scroll 0% 0%; color: rgb(255, 255, 255); font-weight: 700; font-size: small;"></div>
			<FORM name="outpatient" id="outpatient" action="outpatientpay.do" method="post">
				<table width="100%" border="0">
					<tr>
						<td colspan="2">
							<table width="100%" border="0">
								<tr>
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
										<input 	name="fetch" type="submit" 	value="Search" id="fetch" onclick="set('search');mandatory();" />
                                       <input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/>

									</td>
									<td width="11%">
										<!--<input 	name="fetch" type="submit" 	value="Search" id="fetch" onclick="set('search');mandatory();" />-->
									</td>
									<td>
									</td>
									<%String epdId="";
									if(form.getEpisodeDetailsTbl()!=null){
										epdId=form.getEpisodeDetailsTbl().getEpisodeId();
									}%>
									<td width="12%" align=right>Episode ID</td>
									<td width="22%">
										<input type="text" 	class="input_field_medium" id="episodeId" readonly="readonly" size="20" 	name="episodeId" value="<%=epdId%>"/>
										<input 	type="hidden" id="receiptNo" name="receiptNo" value="<%=form.getReceiptNo()%>"/>
									</td>
								</tr>
								<tr>
									<td align=right>Patient Name</td>
									<td>
										<input type="text" class="input_field_medium" id="patientName" readonly="readonly" size="20" name="patientName" value="<%=patFullName%>"/>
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
								<tr>
									<td align=right>Consulting Dr.</td>
									<td width="18%">
										<input type="text" class="input_field_medium" id="consultingDr" readonly="readonly" size="20" name="consultingDr" value="<%=name%>"/>
										<input type="hidden" class="input_field_medium" id="consultingDrId"  name="consultingDrId" value="<%=consultingDrId%>"/>
									</td>
									<td align=right >Ref. Source</td>
									<td>
										<input type="text" class="input_field_medium" id="refDoctor" readonly="readonly" size="15" name="refDoctor" value='<%=refDoc%>'/>
									</td>
									<td align=right >Ref. Hospital</td>
									<td>
										<input type="text" class="input_field_medium" id="refHospital" readonly="readonly" size="20" name="refHospital" value=''/>
									</td>
								</tr>
								<tr >
									<td align=right>Payer-Plan</td>
									<td>
									<%	String payerId = "";
										String payerDesc = "";
										int g=0;
										if ( form.getPatientDetailsTbl() != null) {
											Hashtable ht1 =	util.getTPAListpayer(form.getPatientDetailsTbl().getPatientId(),form.getEpisodeDetailsTbl().getEpisodeId());
											ArrayList listOfIds1 = (ArrayList) ht1.get("Ids");
											Hashtable ht =	util.getTPAListpayer1(form.getPatientDetailsTbl().getPatientId(),form.getEpisodeDetailsTbl().getEpisodeId());
											ArrayList listOfIds = (ArrayList) ht.get("Ids");
											if (listOfIds != null) {
											g = listOfIds1.size();%>	
									<%			for (int i = 0; i < listOfIds.size(); i++) {
													payerId = listOfIds.get(i).toString();
													payerDesc = ht.get(payerId).toString();
													if(i==0){%>
														<%=payerDesc%>	
									<%				}else{%>
														,<%=payerDesc%>
									<%				}
												}
												//System.out.println("..........................................>>>"+payerId);
												%>
												<input type="hidden"  id="payerId" name="payerId" value="<%=payerId%>"/>
												<input type="hidden"  id="payerName" name="payerName" value="<%=payerDesc%>"/>
										<%	}
										}%>
									</td> 
									<td align=right>Outstanding Amt</td>
									<td>
										<input type="text" class="input_field_medium" id="outStanding" readonly="readonly" size="15" name="outStanding" value="<%=outStandingAmt%>"/>
									</td>
								</tr>
								<%	String episodetype = form.getEpisodeType();
									int length	=	0;
									Double discountAmtSum	=	0.0;
									Double amtSum			=	0.0;
									/* String patientType="";
									if(request.getAttribute("patientType")!=null && !request.getAttribute("patientType").equals("")){
										patientType= request.getAttribute("patientType").toString();
										 System.out.println("=======patientType========="+patientType);
									}
									else{
										patientType=null;
									} */
									if ( (episodetype.equalsIgnoreCase("opd") || episodetype.equalsIgnoreCase("proc") || episodetype.equalsIgnoreCase("diag") || episodetype.equalsIgnoreCase("hlck") || episodetype.equalsIgnoreCase("tc") || episodetype.equalsIgnoreCase("emg"))&& patientType!="CREDIT" ) {
										System.out.println("=======if condition========="); 
										if(request.getAttribute("totalAmount")!=null){
											MaterialGroupAmountVO vo	=	new MaterialGroupAmountVO();
											ArrayList al 				=	(ArrayList)request.getAttribute("totalAmount");%>
								<tr >
									<td colspan="6">
										<table width="100%" style="display:table;" id="groupId">
											<tr><td colspan="5"><fieldset class="step"><legend>Service Details</legend></fieldset></td></tr>
											<tr  class="hder" width="100%">
												<th width="450" align="center">S.No</th>
												<th width="650" align="center">Service Group Name</th>
												<th width="450" align="center">Amount</th>
											
												<!--<th width="200" align="center">Authorize</th>
												<th width="200" align="center">remarks</th>-->
											</tr>
											<input type="hidden" id="length" name="length" value="<%=al.size()%>"/>
										<% length=al.size();
											int a=0;
											int serCount = 0;
											for(int i=1; i<=al.size();i++){
												vo	=	(MaterialGroupAmountVO)al.get(i-1);
												//System.out.println("........"+vo.getMaterialGroupSpId()+""+vo.getTotalAmount());
												%>
												<tr  width="100%">
													<input type="hidden" id="materialGroupId<%=i%>" name="materialGroupId<%=i%>" value="<%=vo.getMaterialGroupSpId()%>"/>
													<td width="400" align="center"><%=i%></td>
													<td width="400" align="left"><input type="text" id="materialGroupDesc<%=i%>" readonly="readonly" size="30" name="materialGroupDesc<%=i%>" value="<%=vo.getMaterialGroupSpDesc()%>"/></td>
													<td width="400" align="center"><input type="text" id="totalAmount<%=i%>" readonly="readonly" size="30" name="totalAmount<%=i%>" value="<%=df.format(vo.getTotalAmount())%>"/></td>
													<!--<td width="200" align="center"><input type="checkbox" id="authorize<%=i%>" name="authorize<%=i%>" onclick="subAmount(<%=i%>)"/></td>
												<td width="200" align="center"><textarea cols="27" rows="2" value="" id="remark<%=i%>" name="remark<%=i%>" class="input_field_medium validate[max[256]]"></textarea></td>-->
												</tr>
												<%	ArrayList al1 = null;
												Double discountAmtGroup	=	0.0;
													al1 = (ArrayList) request.getAttribute("list");
													if (al1 != null) {
														//System.out.println("arraylist------" + al1.size());
														Iterator it = al1.iterator();
														while (it.hasNext()) {
															a++;
															PaymentDetailsTbl pBean = (PaymentDetailsTbl) it.next();
															if((vo.getMaterialGroupSpId()).equals(pBean.getMaterialId())){
																serCount++;
																double sprice = pBean.getSerprice();
																String serName= pBean.getSerName();
																discountAmtGroup	=	discountAmtGroup	+	pBean.getDisByService();
																amtSum				=	amtSum		+	pBean.getSerprice();
																%>
																<tr  width="100%">
																	<td width="200"><input type="hidden" id="materialServiceId<%=serCount%>" name="materialServiceId<%=serCount%>" value="<%=pBean.getMaterialServiceId()%>" /></td>
																	<td width="200" align="left"><%=pBean.getSerName()%></td>
																	<%if(pBean.getDisByService()>0){%>
																		<td width="200" align="left"><%=df.format(pBean.getSerprice())%>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%=pBean.getDisByService()%>(D)</td>
																	<%}else{%>
																		<td width="200" align="left"><%=df.format(pBean.getSerprice())%></td>
																	<%}%>
																	<td width="200" align="left">
																	<input type="hidden" id="servicePrice<%=serCount%>" name="servicePrice<%=serCount%>" value="<%=pBean.getSerprice()%>" />
																	<input type="hidden" id="matGrpId<%=serCount%>" name="matGrpId<%=serCount%>" value="<%=pBean.getMaterialId()%>" />
																	<input type="hidden" id="servRendId<%=serCount%>" name="servRendId<%=serCount%>" value="<%=pBean.getServiceRender()%>" />
																	<input type="hidden" id="billHeadsId<%=serCount%>" name="billHeadsId<%=serCount%>" value="<%=pBean.getBillHeadsId()%>" />
																	</td>
																	<td width="200"></td>
																	<td width="200" align="right"></td>
																</tr>
														<%	}
														}
													}%>	
												<input type="hidden" id="discountAmtGrp<%=i%>" name="discountAmtGrp<%=i%>" value="<%=discountAmtGroup%>">
											<% 
												discountAmtSum	=	discountAmtSum	+	discountAmtGroup;
											}%>
											<input type="hidden" id="materialIdsTblLength" name="materialIdsTblLength" value="<%=serCount%>" />
										</table>
									</td>	
								</tr>
									<%	}	
									}else{
										ArrayList al1 = null;
										Double discountAmtGroup	=	0.0;
											al1 = (ArrayList) request.getAttribute("list");
											if (al1 != null) {
												Iterator it = al1.iterator();
												while (it.hasNext()) {
												PaymentDetailsTbl p1= (PaymentDetailsTbl)it.next();
												amtSum				=	amtSum		+	p1.getSerprice();
												discountAmtSum = discountAmtSum + p1.getDisByService();
												}
											}
										}%>
								<% 
								double discAmount1= 0.00;
								if(request.getAttribute("totalDiscAmount")!=null){
									discAmount1= Double.parseDouble(request.getAttribute("totalDiscAmount").toString());
								}
								double dietamount = form.getDietbillAmount();
								double dietminamount = form.getDietminAmt();
								double billamount = form.getAmount();
								//System.out.println("billamount---"+form.getAmount());
								double totalbill1 = (dietamount * 1) + (billamount * 1);
								double minamt = 0.00;
								if(form.getTotalMinAmount()!=null){
									minamt = form.getTotalMinAmount();
								}
								double totalminamt = (dietminamount * 1) + (minamt * 1);
								double discount = form.getTotalDiscount();
								double amountpaid = form.getAmtPaid();
								double totalbill = totalbill1 - discount;
								double utilised = form.getUtilisedAmount();
								double totalpaid = (amountpaid * 1) + (utilised * 1);
								double due		=0.0;
								if ( (episodetype.equalsIgnoreCase("opd") || episodetype.equalsIgnoreCase("proc") || episodetype.equalsIgnoreCase("diag") || episodetype.equalsIgnoreCase("hlck") || episodetype.equalsIgnoreCase("tc") || episodetype.equalsIgnoreCase("emg")) && patientType!="CREDIT" ){ %>
									<% 
									System.out.println("......discountAmtSum......"+discountAmtSum);
									System.out.println("....amtSum......"+amtSum);
									due = amtSum - discountAmtSum;
									System.out.println(".----due--- for cash.."+due);
								}else if ((episodetype.equalsIgnoreCase("opd") || episodetype.equalsIgnoreCase("proc") || episodetype.equalsIgnoreCase("diag") || episodetype.equalsIgnoreCase("hlck") || episodetype.equalsIgnoreCase("tc") || episodetype.equalsIgnoreCase("emg")) && patientType=="CREDIT" ){
									 //due = totalbill - totalpaid;
									 if(appStatus.equals("true")){
										 due = patientCont - discAmount1;
									 }else{
										 due = amtSum - discountAmtSum;
									 }
									System.out.println(".----due--- for credit.."+due);
								}else {
									System.out.println(".----due--- for IP.."+due);
									due = totalbill - totalpaid;
								}
								double authAmt	=0;
								if(form!=null && form.getAuthorizedAmt()!=null){
									//System.out.println("////////");
									authAmt	=	form.getAuthorizedAmt();
								}
								//due = due - authAmt;
								//System.out.println("totalbill---"+totalbill);
								%>	
								<tr id="transType" style="display:table-row">
									<% if (episodetype.equalsIgnoreCase("")) {%>
											<td colspan="3" align=right>Transaction Type<span class="mandatory">*</span></td>
												<td align=left colspan="4">
												<select name="paymentType" id="paymentType" class="input_field_mdropdown validate[required]">
													<option value="" >select</option>
													<option value="OPCS" >OP Bill No. for Cash Patients</option>
													<!-- <option value="OPCR" >OP Bill No. for Credit Patients</option> -->
													<option value="IPRC" >IP Clearance</option>
													<option value="IPAR" >IP Advance Payment</option>
													<!-- <option value="DPST" >From Deposit</option> -->
													<!--<option value="DONATION">DONATION</option>-->
									</select>
											</td>
					<%					}
										if (episodetype.equalsIgnoreCase("opd") || episodetype.equalsIgnoreCase("proc") || episodetype.equalsIgnoreCase("diag") || episodetype.equalsIgnoreCase("hlck") || episodetype.equalsIgnoreCase("emg") || episodetype.equalsIgnoreCase("tc")) {%>
											<td colspan="3" align=right>Transaction Type<span class="mandatory">*</span></td>
					<%							if(payerId.equals("0110000006")){//self %>
													<td align=left colspan="4">	<select	name="paymentType" id="paymentType" class="input_field_mdropdown validate[required]" onChange="selectPayer(this.value)";>
														<option value="" >select</option>
														<option value="OPCS" selected="selected">OP Bill No. for Cash Patients</option>
														<!-- <option value="DPST" >From Deposit</option> -->
													</select>
													</td>	
					<%							}else{%>
													<td align=left colspan="4">	<select	name="paymentType" id="paymentType" class="input_field_mdropdown validate[required]" onChange="selectPayer(this.value)";>
															<option value="" >select</option>
															<option value="OPCS" >OP Bill No. for Cash Patients</option>
															<!-- <option value="OPCR" >OP Bill No. for Credit Patients</option>-->
															<!-- <option value="DPST" >From Deposit</option> -->
														</select>
													</td>
					<%							}
										}
										if (episodetype.equalsIgnoreCase("ipd") || episodetype.equalsIgnoreCase("dac")) {%>
											<td colspan="3" align=right>Transaction Type<span class="mandatory">*</span></td>
											<td align=left colspan="4">
												<select name="paymentType" id="paymentType" class="input_field_mdropdown validate[required]" onChange="removeValidationForIP(this.value)";>
													<option value="" >select</option>
													<option value="IPRC" >IP Clearnace</option>
													<option value="IPAR" >IP Advance Payment</option>
													<!-- <option value="DPST" >From Deposit</option> -->
													<!-- <option value="DONATION">DONATION</option> -->

												</select>
											</td>
					<%					}%>
								</tr>
								<!-- added code for From deposit -->
								<tr id="depositId" >
									<td align="right" colspan="3">From Deposit:</td>
									<td ><input type="checkbox" class="input_field_medium" id="fromDepositAmount" name="fromDepositAmount" value="DPST" onclick="getAmountFromDeposit(this.value)" /></td>
								</tr>
								<tr id="depositRow" style="display:none">
									<td align=right colspan="3">Deposit Amount</span></td>
									<td colspan="4" align=left><input type="text" class="input_field_medium" maxlength="10" name="depositAmt" id="depositAmt" style="direction:RTL;" readonly="readonly" value="0.0" size=11 /></td>
								</tr>
								
								<tr>	
									<td align=right colspan="3">Bill Amount</td>
							<%		String epitypes = form.getEpisodeType();
									Double totNotPayAmt	=	0.0;
									if ((epitypes.equalsIgnoreCase("opd") || epitypes.equalsIgnoreCase("proc") || epitypes.equalsIgnoreCase("diag") || epitypes.equalsIgnoreCase("hlck") || epitypes.equalsIgnoreCase("tc") || epitypes.equalsIgnoreCase("emg")) && patientType!="CREDIT") {
										if(request.getAttribute("totalPayAmountByEpisodeServices")!=null){
											totNotPayAmt= Double.parseDouble(request.getAttribute("totalPayAmountByEpisodeServices").toString());
										}%>
									<td align=left colspan="4">
										<input type="text" class="input_field_medium" id="amount" readonly="readonly" style="direction:RTL;" size="11" name="amount" value="<%=df.format(totNotPayAmt)%>"/>
									</td>
								<%	}else if((epitypes.equalsIgnoreCase("opd") || epitypes.equalsIgnoreCase("proc") || epitypes.equalsIgnoreCase("diag") || epitypes.equalsIgnoreCase("hlck") || epitypes.equalsIgnoreCase("tc") || epitypes.equalsIgnoreCase("emg")) && patientType=="CREDIT"){ 
								        if(appStatus.equals("true")){ %>
								        	<td align=left colspan="4">
											<input type="text" class="input_field_medium" id="amount" readonly="readonly" style="direction:RTL;" size="11" name="amount" value="<%=df.format(patientCont)%>"/>
											</td>
								        <% }else{
								        	if(request.getAttribute("totalPayAmountByEpisodeServices")!=null){
												totNotPayAmt= Double.parseDouble(request.getAttribute("totalPayAmountByEpisodeServices").toString());
											}%>
										<td align=left colspan="4">
											<input type="text" class="input_field_medium" id="amount" readonly="readonly" style="direction:RTL;" size="11" name="amount" value="<%=df.format(totNotPayAmt)%>"/>
										</td>
								       <% }%>
									<%  }else{%>
									<td align=left colspan="4">
										<input type="text" class="input_field_medium" id="amount" readonly="readonly" style="direction:RTL;" size="11" name="amount" value="<%=df.format(Math.round(totalbill1))%>"/>
									</td>
								
								<%}%>
									
								</tr>
								
								<tr>
									<td align=right colspan="3">Less Discount</td>
									<%	String episodetypes = form.getEpisodeType();
										Double discountAmt	=	0.0;
										if (episodetypes.equalsIgnoreCase("opd") || episodetypes.equalsIgnoreCase("proc") || episodetypes.equalsIgnoreCase("diag") || episodetypes.equalsIgnoreCase("hlck") || episodetypes.equalsIgnoreCase("emg") || episodetypes.equalsIgnoreCase("tc")) {
											if(request.getAttribute("totalDiscAmount")!=null){
												discountAmt= Double.parseDouble(request.getAttribute("totalDiscAmount").toString());
											}%>
											<td colspan="4" align=left>
												<input type="text" class="input_field_medium" id="lessDiscount" readonly="readonly" style="direction:RTL;" size=11 name="lessDiscount"  value="<%=df.format(discountAmt)%>"/>
												<input	type="hidden" id="discountID" name="discountID" value="<%=discId%>"/>
											</td>
									<%	}else{%>
											<td colspan="4" align=left>
												<input type="text" class="input_field_medium" id="lessDiscount" readonly="readonly" style="direction:RTL;" size=11 name="lessDiscount" onblur="getTotal()" value="<%=df.format(form.getTotalDiscount())%>"/>
												<input	type="hidden" id="discountID" name="discountID" value="<%=discId%>"/>
											</td>
									<%	}%>
								</tr>
								<tr>
									<td align=right colspan="3">Total Bill Amount</td>
									<%	String etypes = form.getEpisodeType();
									
									Double totalBillAmount	=	0.0;
									
									if ((etypes.equalsIgnoreCase("opd") || etypes.equalsIgnoreCase("proc") || etypes.equalsIgnoreCase("diag") || etypes.equalsIgnoreCase("hlck") || etypes.equalsIgnoreCase("tc") || etypes.equalsIgnoreCase("emg")) && patientType!="CREDIT") {
										System.out.println("aaaa");
										if(request.getAttribute("totalBillAmount")!=null){
											totalBillAmount= Double.parseDouble(request.getAttribute("totalBillAmount").toString());
										}%>
										<td colspan="4" align=left>
										<input type="text" 	class="input_field_medium" id="totalBillAmount" style="direction:RTL;" readonly="readonly" size=11 name="totalBillAmount" value="<%=df.format(totalBillAmount)%>"	/>
										</td>
										
								<%	} else if ((etypes.equalsIgnoreCase("opd") || etypes.equalsIgnoreCase("proc") || etypes.equalsIgnoreCase("diag") || etypes.equalsIgnoreCase("hlck") || etypes.equalsIgnoreCase("tc") || etypes.equalsIgnoreCase("emg")) && patientType=="CREDIT") { %>
									
									      <% if(appStatus.equals("true")){ %>
								        	<td align=left colspan="4">
											<input type="text" class="input_field_medium" id="totalBillAmount" readonly="readonly" style="direction:RTL;" size="11" name="totalBillAmount" value="<%=df.format(patientCont - discountAmt)%>"/>
											</td>
								        <% }else{
								        	if(request.getAttribute("totalBillAmount")!=null){
												totalBillAmount= Double.parseDouble(request.getAttribute("totalBillAmount").toString());
											}%>
										<td align=left colspan="4">
											<input type="text" class="input_field_medium" id="totalBillAmount" readonly="readonly" style="direction:RTL;" size="11" name="totalBillAmount" value="<%=df.format(totalBillAmount)%>"/>
										</td>
								       <% }%>
									
								<%  }else{%>
								<td colspan="4" align=left>
										<input type="text" 	class="input_field_medium" id="totalBillAmount" style="direction:RTL;" readonly="readonly" size=11 name="totalBillAmount" 	value="<%=df.format(Math.round(totalbill))%>"/>
									</td>
								<%}%>
								
									
								</tr>
								
		<%						if (episodetype.equalsIgnoreCase("opd") || episodetype.equalsIgnoreCase("proc") || episodetype.equalsIgnoreCase("diag") || episodetype.equalsIgnoreCase("hlck") || episodetype.equalsIgnoreCase("emg") || episodetype.equalsIgnoreCase("tc")) {%>
								<tr >
									<td align=right colspan="3">Amt-Paid</td>
									<td colspan="4" align=left>
										<input type="text" class="input_field_medium" id="amountPaid" readonly="readonly" style="direction:RTL;" size=11 name="amountPaid" 	value=0.0 " />
									</td>
								</tr>
			<%					}								
								if (episodetype.equalsIgnoreCase("ipd") ||  episodetype.equalsIgnoreCase("dac")) {%>
								<tr>
									<td align=right colspan="3">Minimum Amount</td>
									<td colspan="4" align=left>
										<input type="text"	class="input_field_medium" 	id="minAmt" readonly="readonly" style="direction:RTL;" size=11 name="minAmt" value="<%=df.format(totalminamt)%>"/>
									</td>
								</tr>
								<%if(g>1){%>
								<tr>
									<td align=right colspan="3">Payer Utilized Amt</td>
									<td colspan="4" align="left">
										<input type="text" 	class="input_field_medium" 	id="utilisedAmount" style="direction:RTL;" readonly="readonly" size=11 name="utilisedAmount" value="<%=df.format(form.getUtilisedAmount())%>"/>
									</td>
								</tr>
								<%}%>
								<tr>
									<td align=right colspan="3">Amt-Paid</td>
									<td align=left colspan="2">
										<input  type="text"	class="input_field_medium" id="amountPaid"  style="direction:RTL;" readonly="readonly" size=11 name="amountPaid" value="<%=df.format(form.getAmtPaid())%>"/>
									</td>
									<td align=right style="display:none;">Total Amt-Paid</td>
									<td  align=left colspan="1" style="display:none;">
										<input  type="text"	class="input_field_medium" id="totalAmount" style="direction:RTL;" readonly="readonly" size=11 name="totalAmount" value="<%=df.format(totalpaid)%>"/>
									</td>
								</tr>
			<%					}	%>								
								<tr>
									<td align=right colspan="3">Amount Due</td>
									<td colspan="4" align=left>
										<input type="text" 	class="input_field_medium" id="dueAmount" readonly="readonly"  style="direction:RTL;" size=11 name="dueAmount" value="<%=df.format(Math.round(due))%>"/>
										<input 	type="hidden" id="fullPayment" 	size=11 name="fullPayment" value=""/>
										<input 	type="hidden" id="payerplanId" size=11 	name="payerplanId" 	value="<%=form.getPayerplanId()%>"/>
										<input 	type="hidden" id="episodeType" 	size=11 name="episodeType" 	value="<%=form.getEpisodeType()%>"/>
									</td>
								</tr>								
								<tr> 
									<td align=right colspan="3">Paying Amount<span class="mandatory">*</span></td>
									<td colspan="4" align=left>
									<%if (episodetype.equalsIgnoreCase("opd") || episodetype.equalsIgnoreCase("proc") || episodetype.equalsIgnoreCase("diag") || episodetype.equalsIgnoreCase("hlck") || episodetype.equalsIgnoreCase("emg") || episodetype.equalsIgnoreCase("tc")) {%>
									<input type="text" class="input_field_medium validate[required,custom[amount]]" style="direction:RTL;" id="payingAmount"   maxlength="12" size=11 name="payingAmount" onblur="outs();validationpaying() " value="<%=df.format(Math.round(due))%>" onKeyup="checkAmount()"/>
                                    <div id="amntInWords" style="display: inline-block; font-size=16px; color: DarkRed; font-weight:bold;"></div>
									    <script>$(function() {checkAmount();});</script>
									<%}else if(episodetype.equalsIgnoreCase("ipd")	|| episodetype.equalsIgnoreCase("dac")) {%>
										<input type="text" class="input_field_medium validate[required,custom[amount]]" style="direction:RTL;" id="payingAmount" maxlength="12" size=11 name="payingAmount"  value="<%=df.format(Math.round(due))%>" onKeyup="checkAmount()"/>
                                    <div id="amntInWords" style="display: inline-block; font-size=16px;color: DarkRed; font-weight:bold;"></div>
										<script>$(function() {checkAmount();});</script>
									<%}else{%>
										<input type="text" class="input_field_medium validate[required,custom[amount]]" style="direction:RTL;" id="payingAmount"  readonly="readonly" maxlength="12" size=11 name="payingAmount"  value="<%=df.format(due)%>" onKeyup="checkAmount()"/>
                                        <div id="amntInWords" style="display: inline-block; color: DarkRed; font-weight:bold;"></div>
										<script>$(function() {checkAmount();});</script>
									<%}%>	
									</td>
								</tr>
								<tr>
									<td align=right colspan="3">Outstanding Amount</span></td>
									<td colspan="4" align=left>
									<%if(episodetype.equalsIgnoreCase("ipd")	|| episodetype.equalsIgnoreCase("dac")) {%>
										<input type="text" maxlength="10" name="outamt" id="outamt" class="input_field_medium" style="direction:RTL;"  onblur="outs()"   readonly="readonly" value="0.0" size="11" style="display:table"/>
									<%}else{%>
									    <input type="text" maxlength="10" name="outamt" id="outamt" class="input_field_medium" style="direction:RTL;"  readonly="readonly" value="0.0" size="11" style="display:table"/>
									<%}%>	
									</td>
								</tr>
								<tr>
									<td align="right" colspan="4">Currency Conversion <input type="checkbox" 	class="input_field_medium" id="curConCheck"  name="curConCheck" onclick="getEnableConversion()" /></td>
								</tr>	
								<tr id="currRowID" style="display:none;">
									<td align="right" colspan="4">Currency 
										<select id="currencyID" name="currencyID" class="input_field_medium validate[required]">
											<option value="">Select</option>
									<%	 	try {
												Hashtable ht		= 	util.getCurrencyList();
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												Integer id=0; String desc="";
												if(listOfIds!=null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();  %>
														<option value="<%=id%>" ><%=desc%></option>
												<%	}
												} 
											}catch(Exception ex) {
												ex.printStackTrace();
											} %>
										</select>
									</td>
								</tr>
								<tr id="refctrRowID" style="display:none;">
									<td align="right" colspan="4">Refactor <input type="text" class="input_field_medium" id="refactor"  name="refactor" onblur="getConvetedVal(this.value)";/></td>
								</tr>
								<tr id="convrtRowID" style="display:none;">
									<td align="right" colspan="4">Converted Amount <input type="text" class="input_field_medium" id="convetedVal"  name="convetedVal"/></td>
								</tr>
								
								
								<%if (episodetype.equalsIgnoreCase("opd") || episodetype.equalsIgnoreCase("proc") || episodetype.equalsIgnoreCase("diag") || episodetype.equalsIgnoreCase("hlck") || episodetype.equalsIgnoreCase("emg") || episodetype.equalsIgnoreCase("tc")) {%>
								<tr>
									<td align=right colspan="3">Authorized Amount</td>
									<td colspan="4" align=left>
										<input type="text" class="input_field_medium" id="authAmt" readonly="readonly" style="direction:RTL;" size=11 name="authAmt" 	value="<%=df.format(authAmt)%>"/>
									</td>
								</tr>
								<%} %> 																							
								<tr>
									<td colspan="7">
										<table width="100%" border="0" id="paymentTbl">
											<tr align="center">
												<td colspan="13" align="left"><fieldset class="step"><legend>Payment Details</legend></fieldset></td>
											</tr>
											<tr class="hder">
												<td width="10%">Payment Mode<span class="mandatory">*</span></td>
												<td width="5%">Amount<span class="mandatory">*</span></td>
												<td width="10%">Card Holder Name<span class="mandatory">*</span></td>
												<td width="10%">Card Number<span class="mandatory">*</span></td>
												<td width="8%">Bank<span class="mandatory">*</span></td>
												<td width="8%">Card Type</td>
												<td width="6%">Batch Number</td>
												<td width="7%">Invoice No.</td>
												<td width="7%" class="invoice">TID</td>
												<td width="6%" >Date<span class="mandatory">*</span></td>
												<td width="7%">Cheque/NEFT R.No<span class="mandatory">*</span></td>
												<td width="6%"class="amd">Remarks</td>
												<td width="5%">Delete</td>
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
																	if(desc.equalsIgnoreCase("cash")){%>
																		<option value="<%=id%>"  selected="selected"> <%=desc%></option>
																	<%}else{%>
																	
																		<option value="<%=id%>" > <%=desc%></option>
																	<%}
															    }	
															}catch(Exception ex){
																ex.printStackTrace();
															} %>
															<!-- <script>
																if(document.getElementById("totalBillAmount").value>=200000){
																	document.getElementById("paymentMode2").value="";
																	$("#paymentMode2 option[value='"+1001+"']").attr("disabled","disabled");
																}
															</script> -->
													</select>
												</td>
												<td align="center"><input type="text" maxlength="10" name="amt2" id="amt2" style="direction:RTL;"   value="<%=df.format(Math.round(due))%>" style="display:table"/></td>
												<td align="center"><input type="text"  name="holderName2" id="holderName2" maxlength="40" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]"  style="display:none"/></td>
												<td align="center"><input type="text" name="cardNumber2" id="cardNumber2"  maxlength="16" class="input_field_medium validate[required,custom[onlyNumbers],minSize[4],maxSize[16]]" style="display:none"/></td>
												<td align="center"><select id="bank2" name="bank2"  class="input_field_medium validate[required]" style="display:none">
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
												<td align="center"><select id="cardType2" name="cardType2"  style="display:none">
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
												<td align="center"><input type="text" name="approvalNo2" id="approvalNo2" class="input_field_medium validate[optional, custom[onlyNumbers,minSize[1]]]" style="display:none"/></td>
												<td align="center"><input type="text" name="tid2" id="tid2" class="input_field_medium validate[optional, custom[onlyNumbers,minSize[3]]]" style="display:none"/></td>
												<td align="center"><input type="text" name="chequeDate2" id="chequeDate2" placeholder="DD/MM/YYYY" size="7"  readOnly> </td>										
												<td align="center"><input type="text" name="chequeNeftRno2" id="chequeNeftRno2"  type="String" style="display:none"/></td>
												<td align="center"><input type="text" name="remarks2" id="remarks2"  style="display:none"/></td>
												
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
<!-- 									<input type="submit" id="save" name="savesss" value="Savesss" onclick="return checkBalance();return validation();"> -->
									<input type="hidden" name="confirm" id="confirm" >
									<TH class=tblFooters align=right colSpan=7>
									<%if (episodetype.equalsIgnoreCase("opd") || episodetype.equalsIgnoreCase("proc") || episodetype.equalsIgnoreCase("diag") || episodetype.equalsIgnoreCase("hlck") || episodetype.equalsIgnoreCase("emg") || episodetype.equalsIgnoreCase("tc")) {%>
										<input type="button" id="billAuthenticate" name="billAuthenticate" value="Authenticate"/>
										<input type="submit" id="save" name="save" value="Save" class="addPointerEvents"  onclick=" set('outPatient');return checkBalance();return validation();">
										<input type="button" id="discount1" name="discount1" value="Discount" onclick="document.location.href='pdiscount.do?patiId=<%=pID%>&episId=<%=epdId%>'">
										<!--  <input type="button" id="privilegeCardDiscount" name="privilegeCardDiscount" style="display:none" value="Privilege Card Discount" onclick="applyPrivilegeCardDiscount()" />-->
						<%			}
									if (episodetype.equalsIgnoreCase("ipd") || episodetype.equalsIgnoreCase("dac")) {%>
										<input type="submit" id="save" name="save" value="Save" class="addPointerEvents"  onclick="set('inPatient'); return checkBalance1();">
										<input type="button"  id="discount1" name="discount1" value="Discount" onclick="document.location.href='pdiscount.do?patiId=<%=pID%>&episId=<%=epdId%>'">
										<!-- <input type="button"  style="display:none" id="discount1" name="discount1" value="Discount" onclick="document.location.href='pdiscount.do?patiId=<%=pID%>&episId=<%=epdId%>'">-->
						<%			}%>
										<input 	type="button" id="reset" name="reset" onclick="refreshCurrentPage();" value="Reset"/>
										<input 	type="button" id="authPrint" name="authPrint" style="display:none" onclick="certify();" value="Print"/>
										<input 	type="button" id="authPrintLogo" name="authPrintLogo" style="display:none" onclick="withoutLogoPrint();" value="WithoutLogoPrint"/>
										<input type="hidden" id="dispatch" name="dispatch">
										<input type="hidden" id="transactionId" name="transactionId" value="2023"/>
										<input type="hidden" id="paymentTblLength" name="paymentTblLength" value="2">
										<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
										<input type="hidden" id="authenticatedBy" name="authenticatedBy" value=""/>
										<input type="hidden" id="renderedText" name="renderedText" value=""/>
										<input type="hidden" id="patientType" name="patientType" value=""/>
										<input type="hidden" id="isPrivilegeDisc" name="isPrivilegeDisc" value="0"/>
										
									</TH>
								</TR>								
							</table>
						</td>
					</tr>		
				</table>			
			</form>
		 <div id="patientCategory-content"></div>
		</div>
		</div>
	</body>