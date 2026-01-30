<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="com.cgsl.neura.bean.PaymentDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.AuthorizeHeaderTbl" %>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="com.cgsl.neura.bean.MaterialGroupAmountVO" %>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%Utility util = Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.AuthorizeHeaderTbl" scope="page" />
	<style>
                .pointerEvents{
                pointer-events:none !important;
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
			$('#chequeDate2').addClass("validate[required,text-input datepicker]");
			$('#chequeNeftRno2').addClass("validate[required,maxSize[9]]");
			$('#tid2').removeClass("validate[optional, custom[onlyNumbers,minSize[3]]]");
		}
		else if(value==1002 || value==1003 ){
			//alert("rk");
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
	}

	
	<%
		TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);
		SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
		
		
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
		String billNo="";
		String fName="";
		String lName="";
		String mName="";
		String dob="";
		String gender="";
		String name="";
		String refDoc="";
		String refHos="";
		String age="";
		double authAmt=0.00;
		double retAmt=0.00;
		double due=0.00;
		if (request.getAttribute("FormBean") != null) {
			form = (AuthorizeHeaderTbl) request.getAttribute("FormBean");
			if(form.getPatientDetailsTbl()!=null){
				patId=form.getPatientDetailsTbl().getPatientId();%>
				document.getElementById('patClear').disabled=false;	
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
				if(form.getPatientDetailsTbl().getDob()!=null){
					age=util.convertDatetoAge(sdf.format(form.getPatientDetailsTbl().getDob()));
				}
				if(form.getPatientPaymentHeaderTbl()!=null){
					billNo = form.getPatientPaymentHeaderTbl().getBillNo();%>
					document.getElementById('billNumber').value= '<%=billNo%>';
		<%		}
				
			}
			
			if(form.getAuthorizeAmount()!=null){
				authAmt=form.getAuthorizeAmount();
				due=form.getAuthorizeAmount();
			}
			if(form.getReturnAmount()!=null && form.getReturnAmount()!=0.0){
				retAmt=form.getReturnAmount();%>
				document.getElementById('retAmtGrid').style.display="table-row";
			<%}
			
			//System.out.println("age-----"+age);
			if(form.getEpisodeDetailsTbl()!=null){
				epdId=form.getEpisodeDetailsTbl().getEpisodeId();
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
			%>
			
			// *** for displaying credit card automatically by sunayana mehar ***
			$('#patientId').attr('readonly', true);
			//document.getElementById('paymentMode2').value = 1001;
			paymentModeSelectInitial();changeMandotory(1001);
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
				source: "ajaxAction.do?dispatch=searchBillNosEpisodesByPatient&authType=OPPharmacyAuth",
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
					$(" #billNo ").val( ui.item.billNo );
					document.getElementById("billNo").readOnly=true;
					/* $(" #amount ").val( ui.item.amount );
					document.getElementById("amount").readOnly=true; */
				//	$(" #episodeType ").val( ui.item.episodeType );
					//document.getElementById("episodeType").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("patientId").value='';
						document.getElementById("episodeId").value='';
						document.getElementById("billNo").value='';
						/* document.getElementById("amount").value=''; */
						//document.getElementById("episodeType").value='';
						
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
				.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+ "-" +item.episode+ "-" +item.openDate+ "-" +item.billNo+ "-" +item.amount+ "</a>" )
				.appendTo( ul );
				
			};	
			
		});
		
		function set(target){ 
			$('#fetch').prop('disabled', true);
			$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 6000)
			document.authorize.dispatch.value=target; 
			$('#authorize').trigger('submit');
			 setTimeout(function () {
				 $('#fetch').prop('disabled', false);
			}, 8000); 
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
			$("#remarks2").removeClass("validate[required]");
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
		
		
		//added function for auth
		
		
		/* function checkBalance(){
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
		
	} */
		
/* 	function validation() {  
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
			// Prevent form submission when "Enter" key is pressed
			$('#authorize').on('keydown', function(e) {
				if (e.key === 'Enter') { 
					e.preventDefault(); // Prevent form submission
					return false; // Optional: Stop further event propagation
				}
			});
			<%if(request.getAttribute("patRecIdList")!=null){
				String id = request.getAttribute("patRecIdList").toString(); %>
				printFile1('<%=id%>');
	<%		}  %>		
			$("#authorize").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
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
	  function addPaymentModeRows(){
		var mlastRow=document.getElementById('paymentTbl').rows.length-1;
		var tbl = document.getElementById('paymentTbl');
		var lastRow = tbl.rows.length;
		// if there's no header row in the table, then iteration = lastRow + 1
		if(lastRow < 20){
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
						if("<%=id%>"!=1007){
							el0.options.add(objOption1)
						}
						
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
				el1.className	=	"input_field_medium validate[required,custom[amount]]"; 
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
				el2.className	=	"input_field_medium validate[optional,custom[onlyLetterSp]]";  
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
				el3.className	=	"input_field_medium validate[optional, custom[onlyNumbers,maxSize[16]]]"; 
				//el3.style.display='table';
				el3.style.display='none';
				cell3.align	=	'center'
				cell3.appendChild(el3);	
			// create a new cell   --4 //text field validation 
			var cell14 		= 	row.insertCell(4);
			var el4 		= 	document.createElement('SELECT');
			el4.name 		= 	'bank' + iteration;
			el4.id 			= 	'bank' + iteration;
			el4.className	=	'input_field_mdropdown validate[optional]';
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
			
			//added code for cheque/neft R.no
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
				message:  'Can Not Allow More Than 19 Rows ', 
				timeout:   2000 
			});
		}	
	}
		
	var datepickerFields = [];
	function deleteRecordFromServicesTable(index) {
    document.getElementById('rowDel' + index).onclick = "";  // Temporarily disable the delete button
    $('<div></div>').appendTo('body')
        .html('<div><h6><br> Do you want to Delete?</h6></div>')
        .dialog({
            modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
            width: '150px', resizable: false,
            buttons: {
                No: function () {
                    $(this).dialog("close");
                    document.getElementById('rowDel' + index).onclick = function() { deleteRecordFromServicesTable(index) };
                },
                Yes: function () {
                    var length = document.getElementById('paymentTbl').rows.length - 1;
					
                   // Track and destroy all datepicker instances in the table before deleting the row
                    $(".hasDatepicker").each(function() {
                        var inputId = $(this).attr('id');
                        datepickerFields.push(inputId);  // Store the ID of the datepicker field
                        if ($(this).data('datepicker')) {
                            $(this).datepicker("destroy");  // Destroy the datepicker instance
                        }
                    });

                    // Delete the row from the table
                    document.getElementById("paymentTbl").deleteRow(index);

                    // Re-index rows after deletion
                    for (var i = index + 1; i <= length; i++) {
                        (function(i) {
                            var j = i - 1;

                            // Update the IDs and names of the form elements to maintain the sequence
                            document.getElementById('paymentMode' + i).id = 'paymentMode' + j;
                            document.getElementById('paymentMode' + j).name = 'paymentMode' + j;
                            document.getElementById('paymentMode' + j).onchange = function() { paymentModeSelect(this.value, j) };

                            document.getElementById('amt' + i).id = 'amt' + j;
                            document.getElementById('amt' + j).name = 'amt' + j;

                            document.getElementById('holderName' + i).id = 'holderName' + j;
                            document.getElementById('holderName' + j).name = 'holderName' + j;

                            document.getElementById('cardNumber' + i).id = 'cardNumber' + j;
                            document.getElementById('cardNumber' + j).name = 'cardNumber' + j;

                            document.getElementById('bank' + i).id = 'bank' + j;
                            document.getElementById('bank' + j).name = 'bank' + j;

                            document.getElementById('cardType' + i).id = 'cardType' + j;
                            document.getElementById('cardType' + j).name = 'cardType' + j;

                            document.getElementById('approvalNo' + i).id = 'approvalNo' + j;
                            document.getElementById('approvalNo' + j).name = 'approvalNo' + j;

                            document.getElementById('tid' + i).id = 'tid' + j;
                            document.getElementById('tid' + j).name = 'tid' + j;

                            document.getElementById('chequeDate' + i).id = 'chequeDate' + j;
                            document.getElementById('chequeDate' + j).name = 'chequeDate' + j;

                            document.getElementById('batchNo' + i).id = 'batchNo' + j;
                            document.getElementById('batchNo' + j).name = 'batchNo' + j;

                            document.getElementById('rowDel' + i).id = 'rowDel' + j;
                            document.getElementById('rowDel' + j).name = 'rowDel' + j;
                            document.getElementById('rowDel' + j).onclick = function() { deleteRecordFromServicesTable(j) };
                        }(i));
                    }

                    // Update the table length
                    document.getElementById('paymentTblLength').value = length - 1;

                    // Hide the table if no rows are left
                    if (document.getElementById('paymentTblLength').value == 0) {
                        document.getElementById("paymentTbl").style.display = "none";
                    }

                      // Reinitialize the datepicker only for relevant elements
                    initializeDatepickers();

                    $(this).remove();
                }
            },
            close: function (event, ui) {
                $(this).remove();
                if (document.getElementById('paymentTblLength').value != 0) {
                    document.getElementById('rowDel' + index).onclick = function() { deleteRecordFromServicesTable(index) };
                }
            }
        });
}


function initializeDatepickers() {
    // Loop through the stored datepicker fields and reinitialize the datepicker on those fields
    datepickerFields.forEach(function(inputId) {
        var inputElement = document.getElementById(inputId);
        if (inputElement) {
            var $input = $(inputElement);

            // Destroy existing datepicker instance only if it exists
            if ($input.data('datepicker')) {
                $input.datepicker("destroy");
            }

            // Reinitialize datepicker with start date from today
            $input.datepicker({
                format: "dd-mm-yyyy",   // Adjust format as needed
                autoclose: true,        // Close calendar after selection
                todayHighlight: true,   // Highlight today's date
                 minDate: 0         // Disable past dates
            });
			// Ensure it updates to today to avoid undefined issues
            //$input.datepicker("setDate", new Date());
        }
    });
	// Clear the stored datepicker fields after initialization
    datepickerFields = [];
}
	function paymentModeSelect(value,iteration){
		//alert('paymentModeSelect:'+document.getElementById("paymentMode2").value);
		if(document.getElementById("paymentMode"+iteration).value=='1001' ){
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
			document.getElementById("remarks"+iteration).style.display="table"; 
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
		}else if(document.getElementById("paymentMode"+iteration).value=='1008'){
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
		}else if(document.getElementById("paymentMode"+iteration).value=='1009'){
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
	//alert('paymentModeSelectInitial:'+document.getElementById("paymentMode2").value);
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

	}else if(document.getElementById("paymentMode2").value=='1008' ){
		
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
	}else if(document.getElementById("paymentMode2").value=='1009' ){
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
	}else if(document.getElementById("paymentMode2").value=='1006' ){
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
	}else{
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
					return false;
				}	
			
		}
		
		//alert(value);
	}
	
	//added function 
	/*function amountAuthBalance(){
		//var tbl = document.getElementById('paymentTbl');
		//var lastRow = tbl.rows.length;
		var amt=0.00;
		var temp =parseFloat(document.getElementById("authAmt1").value);//added for initial auth amount 
		//for(var i=3;i<lastRow;i++){
			if(document.getElementById("discountAmount").value !=""){ 
				amt	=	amt	+	parseFloat(document.getElementById("discountAmount").value); 
			}	
		//}
		//var payingAmt	=	parseFloat(document.getElementById("payingAmount").value);
		//var authAmt	=	parseFloat(document.getElementById("authAmt").value);
		
		var remainPayingAmt	= temp	-	amt; 
		var remainauthAmt		= temp	-	amt;
		if(remainPayingAmt >0 && remainauthAmt >0){
			document.getElementById("payingAmount").value	=	remainPayingAmt; 
			//document.getElementById("authAmt").value	=	remainauthAmt;  //commneted by uday
		}else{
			document.getElementById("discountAmount").value	=	0.00;
		} 
		//alert(value);
	}*/
	
	//added function: by uday
	function enableFields1(){
		var discAmt = document.getElementById("discountAmount").value;
		if(discAmt!='' && discAmt>0){
			//document.getElementById("disctable").style.display="block";
			document.getElementById("TBREMARKS").style.display=""; //need to write 
			document.getElementById("TBAAuth").style.display=""; //need to write 
			document.getElementById("discountAuthenticate1").style.display="";
			//document.getElementById("SDSAuth").style.display="none";
			//document.getElementById("discOnService").style.display="none";
			//document.getElementById("remarksTextHead").style.display="table-cell";
			//document.getElementById("remarksText").style.display="table-cell";
		}else if(discAmt==0){
			//document.getElementById("disctable").style.display="none";
			document.getElementById("TBREMARKS").style.display="none"; //need to write 
			document.getElementById("TBAAuth").style.display="none"; //need to write 
			document.getElementById("discountAuthenticate1").style.display="none";
			//document.getElementById("discOnService").style.display="none";
			//document.getElementById("remarksTextHead").style.display="none";
			//document.getElementById("remarksText").style.display="none";
			
		}
	}	
	
	function enableFields2(){
		var discAmt = document.getElementById("discountAmount").value;
		if(discAmt!='' && discAmt>0){
			//document.getElementById("disctable").style.display="block";
			document.getElementById("TBPartialAuth").style.display=""; //need to write 
			document.getElementById("TBPartialAuth").style.display=""; //need to write 
			document.getElementById("discountAuthenticate1").style.display="";
			//document.getElementById("SDSAuth").style.display="none";
			//document.getElementById("discOnService").style.display="none";
			//document.getElementById("remarksTextHead").style.display="table-cell";
			//document.getElementById("remarksText").style.display="table-cell";
		}else if(discAmt==0){
			//document.getElementById("disctable").style.display="none";
			document.getElementById("TBPartialAuth").style.display="none"; //need to write 
			document.getElementById("TBPartialAuth").style.display="none"; //need to write 
			document.getElementById("discountAuthenticate1").style.display="none";
			//document.getElementById("discOnService").style.display="none";
			//document.getElementById("remarksTextHead").style.display="none";
			//document.getElementById("remarksText").style.display="none";
			
		}
	}	
	
	function checkFields(){
		if(document.getElementById("discountAmount").value>0){
			if(document.getElementById("remarks").value==""){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Authencate', 
						message:  'Please Enter Remarks', 
						timeout:   2000 
					});
			
				}
				if(document.getElementById('authorizedby').selectedIndex == ''){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Authencate', 
						message:  'Please Select authorizeBy', 
						timeout:   2000 
					});
				}
		}
	}
	
	function checkBalance() {
    var payingAmt = parseFloat(document.getElementById("payingAmount").value);
    var authAmt = parseFloat(document.getElementById("authAmt").value);
    var discountAmt = parseFloat(document.getElementById("discountAmount").value);

    if (discountAmt > 0.0) {
        if (document.getElementById("authenticatedBy").value == "") {
            jQuery.blockUI({
                theme: true,
                title: 'Authenticate',
                message: 'You need to Authenticate',
                timeout: 2000
            });
            return false;
        }
    }

    var newoutamount = parseFloat(document.getElementById("outamt").value);
    var tbl = document.getElementById('paymentTbl');
    var lastRow = tbl.rows.length;
    var totalAmt = 0.0;
    var newbal = newoutamount + discountAmt + payingAmt;

    for (var i = 2; i < lastRow; i++) {
        if (document.getElementById("amt" + i).value != "") {
            totalAmt = totalAmt + parseFloat(document.getElementById("amt" + i).value);
        }
    }

    // Validate if the paying amount exceeds the outstanding amount
    if (newoutamount < 0) {
        jQuery.blockUI({
            theme: true,
            title: 'PAYMENT',
            message: 'Paying Amount Is Greater Than The Outstanding Amount',
            timeout: 2000
        });
        return false;
    }

    // Validate if paying and discount amounts do not exceed the authorized amount
    if (authAmt < (payingAmt + discountAmt)) {
        jQuery.blockUI({
            theme: true,
            title: 'PAYMENT',
            message: 'Sum of Paying and Discount amount should not exceed the authorized amount',
            timeout: 2000
        });
        return false;
    }

    // Validate if paying amount is entered and if it matches authorized amount
    if (authAmt != discountAmt) {
        if (payingAmt == 0.00) {
            jQuery.blockUI({
                theme: true,
                title: 'PAYMENT',
                message: 'Please enter paying amount',
                timeout: 2000
            });
            return false;  // This prevents further action
        }
    }

    // Check if paying amount exceeds the authorized amount
    if (payingAmt > authAmt) {
        jQuery.blockUI({
            theme: true,
            title: 'PAYMENT',
            message: 'Paying amount should not exceed the authorized amount',
            timeout: 2000
        });
        return false;
    }

    // Check if discount amount exceeds the authorized amount
    if (discountAmt > authAmt) {
        jQuery.blockUI({
            theme: true,
            title: 'PAYMENT',
            message: 'Discount amount should not exceed the authorized amount',
            timeout: 2000
        });
        return false;
    }

    // Check if paying amount matches the total amount
    if (payingAmt != totalAmt) {
        jQuery.blockUI({
            theme: true,
            title: 'PAYMENT',
            message: 'Amount should match in payment mode',
            timeout: 2000
        });
        return false;
    }

    // Final check if paying amount is valid
    if (payingAmt <= 0) {
        jQuery.blockUI({
            theme: true,
            title: 'PAYMENT',
            message: 'Amount should be greater than zero',
            timeout: 2000
        });
        return false;
    }

    // If all conditions pass, proceed with the action
    if (authAmt >= payingAmt) {
        return true; // This allows the save action to proceed
    } else {
        jQuery.blockUI({
            theme: true,
            title: 'PAYMENT',
            message: 'Sum of Paying Amount, Outstanding and Discount amount is not equal to total due amount',
            timeout: 2000
        });
        return false;
    }
}

	function outs(){
		var pay 		= document.getElementById("payingAmount").value;
		var authamount	= document.getElementById("authAmt").value;
		var dispay		= document.getElementById("discountAmount").value;
		var retAmt		= document.getElementById("retAmt").value;
		//var outstanding = authamount - pay - dispay-retAmt;
		var outstanding = authamount - pay - dispay;
		//alert("-----pay-----"+pay+"------authamount----"+authamount+"-----dispay-----"+dispay+"------outstanding-------"+outstanding.toFixed(2));
		if(dispay>0){
			document.getElementById("outamt").value = outstanding.toFixed(2);
		}
		else{
			document.getElementById("outamt").value = outstanding.toFixed(2);
		}
		document.getElementById("amt2").value = pay;
	}
		function resetValues(){
			  var length = document.getElementById('paymentTbl').rows.length - 1;
			 for(i=2;i<=length;i++){
				 $('#paymentMode'+i).addClass("validate[optional");
			    $('#amt'+i).addClass("validate[optional,custom[amount]]");
				$('#holderName'+i).addClass("validate[optional,custom[onlyLetterSp]]");
				$('#cardNumber'+i).addClass("validate[optional, custom[onlyNumbers,maxSize[16]]]");
				$('#bank'+i).addClass("validate[optional]");
				$('#cardType'+i).addClass("validate[optional]");
				$('#batchNo'+i).addClass("validate[optional]");
				$('#approvalNo'+i).addClass("validate[optional]");
				$('#chequeDate'+i).addClass("validate[optional, text-input datepicker]");
				$('#chequeNeftRno'+i).addClass("validate[optional]");
				$('#remarks'+i).addClass("validate[optional]");
				$('#tid'+i).removeClass("validate[optional, custom[onlyNumbers,minSize[10],maxSize[10]]]");  
			 }
			 document.getElementById("payingAmount").value='0.00';
			document.getElementById("discountAmount").value='0.00';
			document.getElementById("outamt").value='0.00';
			document.getElementById("remarks").value='';
			document.getElementById("authorizedby").value='';
			document.getElementById("amt2").value='';
			document.getElementById("remarks2").value='';
			var billNo = document.getElementById("billNumber").value;
			document.getElementById("billNo").value='<%=billNo%>';
			var table = document.getElementById("paymentTbl");
			var rows = table.getElementsByTagName("tr");
			for (var i = rows.length - 1; i >= 3; i--) {
				table.deleteRow(i); // Delete each new row
			}
		}
	</script>
</head>
<body >
	<div id="content">            
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>OP Pharmacy Authorization</h3>    
			</div>
			<FORM name="authorize" id="authorize" action="authorizePharmacyBillingAction.do" method="post">
				<table width="100%" border="0">
					<tr>
						<td colspan="2">
							<table width="100%" border="0">
								<tbody>									
									<tr >
									<%
										String patientId="";
										if(form.getPatientDetailsTbl()!=null){
											patientId=form.getPatientDetailsTbl().getPatientId();
										}
									%>
										<td width="16%" align=right>Patient Id<span class="mandatory">*</span></td>
										<td width="30%">
											<input type="text" 	class="input_field_medium validate[required,custom[onlyLetterNumber]]" id="patientId" maxlength="14" size="20" name="patientId" value="<%=patientId%>" />
											<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/>
										</td>
										<td width="11%">
											<input 	name="fetch" type="submit" 	value="Search" id="fetch" onclick="set('opdAuthorizeSearchNew');mandatory();" />
										</td>
										<td></td>
										<%
											String episodeId="";
											if(form.getEpisodeDetailsTbl()!=null){
												episodeId=form.getEpisodeDetailsTbl().getEpisodeId();
											}
										%>
									<td width="12%" align=right>Episode Id</td>
										<td width="22%">
											<input type="text" 	class="input_field_medium" id="episodeId" readonly="readonly" size="20" 	name="episodeId" value="<%=episodeId%>"/>
										</td>
									</tr>
									<tr>
									<td width="12%" align=right>Bill No.</td>
									<td>
									<input type="text" id="billNo" name="billNo" value="<%=billNo%>"/> 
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
											if ( form.getPatientDetailsTbl() != null) {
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
										<td align=right colspan="3">Authorized Amount</td>
										<td colspan="4" align=left>
											<!-- added hidden field to change authorized amount and paying amount based on discount field value --> 
											<input type="hidden" class="input_field_medium" id="authAmt1" readonly="readonly"  name="authAmt1" 	value="<%=df.format(authAmt)%>"/>
											<input type="text" class="input_field_medium" id="authAmt" readonly="readonly"  name="authAmt" 	value="<%=df.format(authAmt)%>" style="direction:RTL;"/>
										</td>
									</tr>
									<tr name="retAmtGrid" id="retAmtGrid" style="display:none;">
										<td align=right colspan="3">Return Amount</td>
										<td colspan="4" align=left>
											<!-- added hidden field to change authorized amount and paying amount based on discount field value --> 
											<input type="hidden" class="input_field_medium" id="retAmt1" readonly="readonly"  name="retAmt1" 	value="<%=df.format(retAmt)%>"/>
											<input type="text" class="input_field_medium" id="retAmt" readonly="readonly"  name="retAmt" 	value="<%=df.format(retAmt)%>" style="direction:RTL;"/>
										</td>
									</tr>
									<tr >
										<td align=right colspan="3">Paying Amount<span class="mandatory">*</span></td>
										<td colspan="4" align=left>
											<!--<input type="text" class="input_field_medium validate[required,custom[amount]]" id="payingAmount" name="payingAmount"  value="<%=df.format(due)%>"/>-->
											<input type="text" class="input_field_medium validate[required,custom[amount]]" id="payingAmount" name="payingAmount" onblur="outs()"  value="0.00" style="direction:RTL;"/>
										</td>
									</tr>
									<tr>
							<td align=right colspan="3">Outstanding Amount</span></td>
							<td colspan="4" align=left><input type="text" class="input_field_medium maxlength="10" name="outamt" id="outamt" style="direction:RTL;"  onblur="outs()"   readonly="readonly" value="0.00" size=11 style="display:table"/></td>
							</tr>
									<tr>
										<td align=right colspan="3">Discount Amount</td>
										<td align=left>
											<!--<input type="text" class="input_field_medium" id="discountAmount" value = '0.0' name="discountAmount" onblur="amountAuthBalance(); enableFields1();"/>-->
											<input type="text" class="input_field_medium" id="discountAmount" value='0.00' name="discountAmount" onblur=" enableFields1();outs()" style="direction:RTL;"/>
										</td>
										
									</tr>
									<!--  Add table here for Directors and RMO -->
									<tr id="TBREMARKS" style="display:none;">
										<td id="remarksTextHead" align="right" colspan="3">Remarks<span class="mandatory">*</span></td>
										<td id="remarksText" align="left"><textarea class="input_field_medium validate[required]"  name="remarks" id="remarks"></textarea></td>
									</tr> 
									<tr id="TBAAuth" style="display:none;">
										<td  align="right" colspan="3">Authorized By<span class="mandatory">*</span></td>
										<td align="left"><select name="authorizedby" id="authorizedby" class="input_field_mdropdown validate[required]">
											<option value="">select</option>
											<option value="Directors" >Directors</option>
											<option value="RMO" >RMO</option>							  										 
											</select>
										</td>
									</tr> 
									<tr id="TBPartialAuth" style="display:none;">
										<td  align="right" colspan="3">Authorized By<span class="mandatory">*</span></td>
										<td align="left"><select name="authorizedby" id="authorizedby" class="input_field_mdropdown validate[required]">
											<option value="">select</option>
											<option value="Directors" >Directors</option>
											<option value="RMO" >RMO</option>							  										 
											</select>
										</td>
									</tr> 
									<!--  end fo the table for Directors and RMO -->
									<!-- <tr id="DiscountAddButtonId" style="display:table;">
										<td colspan="4" align="right">
											<input type="button" id="btnDis" value="Add Row" onClick="addDiscountRows()">
										</td>
									</tr> -->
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
											<td width="7%">Cheque/NEFT R.No.<span class="mandatory">*</span></td>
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
												</select>
												<script>
												 $("#paymentMode2 option[value=1007]").hide();
														</script>
											</td>
											<td align="center"><input type="text" maxlength="10" name="amt2" id="amt2" style="direction:RTL;"   value="<%=df.format(due)%>" style="display:table"/></td>
											<td align="center"><input type="text" maxlength="10" name="holderName2" id="holderName2" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]"  style="display:none"/></td>
											<td align="center"><input type="text" name="cardNumber2" id="cardNumber2"  maxlength="16" class="input_field_medium validate[required,custom[onlyNumbers],minSize[4],maxSize[16]]" style="display:none"/></td>
											<td align="center"><select id="bank2" name="bank2" class="input_field_medium validate[required]" style="display:none">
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
													<option value="VISA" >VISA CARD</option>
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
										<TH class=tblFooters align=right colSpan=7>
											<!-- <input type="submit" id="save1" name="save1" value="Save1" onclick="return checkBalance();"> -->
											<input type="hidden" id="authenticatedBy" name="authenticatedBy" value=""/> 
											<input type="button" id="discountAuthenticate1" name="discountAuthenticate1" value="Authenticate" onClick="checkFields()" style="display:none;"/>
											<%if(request.getAttribute("patRecIdList")!=null){ %>
												<input type="button" id="print" name="print" value="Print without Logo" onclick="WithoutLogoPrint()">
											<%}else{ %>
												<input type="button" id="save" name="save" value="Save" class="addPointerEvents" onclick="if (checkBalance()) { set('authorizedAmountPay');} else { return false; }">

												<input type="button" id="reset" name="reset" onclick="resetValues();return removeValidation();" value="Reset"/>
											
											<%} %>
											<input type="hidden" id="dispatch" name="dispatch">
											<input type="hidden" id="paymentTblLength" name="paymentTblLength" value="2">
											<input type="hidden" id="authPaymentMode" name="authPaymentMode" 	value="opPharmacyAuthorize"/>
											<input type="hidden" id="billNumber" name="billNumber" 	value=""/>
											
											<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
																							
										</TH>
									</TR>
								</tbody>
							</table>
						</td>
					</tr>		
				</table>			
			</form>
			<div id="patientCategory-content"></div>
		</div>
	</div>
</body>